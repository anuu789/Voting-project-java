package com.voting.model;

public class Candidate {
	  private int id;
	    private String name;
	    private int voteCount;

	    public Candidate() {}

	    public Candidate(int id, String name, int voteCount) {
	        this.id = id;
	        this.name = name;
	        this.voteCount = voteCount;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public int getVoteCount() {
	        return voteCount;
	    }

	    public void setVoteCount(int voteCount) {
	        this.voteCount = voteCount;
	    }

	    @Override
	    public String toString() {
	        return "Candidate [id=" + id + ", name=" + name + ", voteCount=" + voteCount + "]";
	    }
}
