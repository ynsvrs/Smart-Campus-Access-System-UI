package com.example.smartcampusaccesssystemui.model

class AccessControlSystem {

    private val accessRules = mutableListOf<AccessRule>()

    fun assignAccess(person: Person, facility: Facility): AccessRule {
        val existingRule = findRule(person, facility)

        if (existingRule != null) {
            existingRule.grant()
            return existingRule
        }

        val rule = AccessRule(person, facility, true)
        accessRules.add(rule)
        return rule
    }

    fun revokeAccess(person: Person, facility: Facility): Boolean {
        val existingRule = findRule(person, facility)

        if (existingRule != null) {
            // If rule exists, mark it as revoked
            existingRule.revoke()
            return true
        } else {
            // If no rule exists but person can access by level,
            // create a REVOKED rule to block them
            if (person.hasAccessLevel(facility.requiredAccessLevel)) {
                val rule = AccessRule(person, facility, false)
                accessRules.add(rule)
                return true
            }
            return false
        }
    }

    private fun findRule(person: Person, facility: Facility): AccessRule? {
        return accessRules.find {
            it.person.id == person.id &&
                    it.facility.id == facility.id
        }
    }

    fun canAccess(person: Person, facility: Facility): Boolean {
        val rule = findRule(person, facility)

        // If there's a rule, use it (could be granted OR revoked)
        if (rule != null) {
            return rule.isActive()
        }

        // If no rule exists, check role-based access
        return person.hasAccessLevel(facility.requiredAccessLevel)
    }

    fun getRulesForPerson(person: Person): List<AccessRule> {
        return accessRules.filter {
            it.person.id == person.id && it.isActive()
        }
    }
}
