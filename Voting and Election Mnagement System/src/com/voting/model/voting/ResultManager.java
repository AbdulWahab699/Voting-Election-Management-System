package com.voting.model.voting;

import com.voting.model.election.Candidate;
import com.voting.model.election.Election;

import java.util.Map;

public class ResultManager {
    //Attributes
    Election election;
    Map<Candidate,Integer> results;

    //Constructor

    public ResultManager(Map<Candidate, Integer> results) {
        this.results = results;
    }
}
