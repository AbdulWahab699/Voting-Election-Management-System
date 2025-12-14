package com.voting.model.voting;

import com.voting.model.election.Candidate;
import com.voting.model.election.Election;
import com.voting.model.user.Voter;
import java.time.LocalDateTime;

public class Vote {
    //Attributes
    private String voteId;
    private LocalDateTime timesStamp;
    Voter voter;
    Candidate candidate;
    Election election;

    //setters and getters

    public String getVoteId() {
        return voteId;
    }

    public void setVoteId(String voteId) {
        this.voteId = voteId;
    }

    public LocalDateTime getTimesStamp() {
        return timesStamp;
    }

    public void setTimesStamp(LocalDateTime timesStamp) {
        this.timesStamp = timesStamp;
    }

    //Constructor

    public Vote(String voteId, LocalDateTime timesStamp) {
        this.voteId = voteId;
        this.timesStamp = timesStamp;
    }
}
