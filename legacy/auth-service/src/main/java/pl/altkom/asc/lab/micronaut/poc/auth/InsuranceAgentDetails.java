package pl.altkom.asc.lab.micronaut.poc.auth;

import lombok.Getter;

import java.util.Collection;

@Getter
class InsuranceAgentDetails {

    private final String username;
    private final String avatarUrl;
    private final Collection<String> roles;

    InsuranceAgentDetails(String username, String avatarUrl, Collection<String> roles) {
        this.username = username;
        this.avatarUrl = avatarUrl;
        this.roles = roles;
    }
}
