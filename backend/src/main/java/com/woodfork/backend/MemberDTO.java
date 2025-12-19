package com.woodfork.backend;

public class MemberDTO{
    private int id;
    private String name;
    private String party;
    private String state;
    private String chamber;
    private int termCount;

    public MemberDTO(int id, String name, String party, String state, String chamber, int terms){
        this.id = id;
        this.name = name;
        this.party = party;
        this.state = state;
        this.chamber = chamber;
        this.termCount = terms;
    }
    public int getID(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public String getParty(){
        return this.party;
    }
    public String getState(){
        return this.state;
    }
    public String getChamber(){
        return this.chamber;
    }
    public int getTermCount(){
        return this.termCount;
    }
}