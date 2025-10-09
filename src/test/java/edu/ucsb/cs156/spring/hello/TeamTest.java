package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returns_correct_equals() {
        Team t2 = new Team("test-team");
        Team t3 = new Team("Different-team-name");
        Team t4 = new Team("test-team");
        t4.addMember("Rob");
        assertEquals(true, team.equals(team));
        assertEquals(false, team.equals("Hello"));

        assertEquals(true, team.equals(t2));
        assertEquals(false, team.equals(t4));
        assertEquals(false, team.equals(t3));
    }

    @Test
    public void hashcode_returns_corect_hashcode() {
        Team t1 = new Team("apple");
        Team t2 = new Team("apple");
        int expectedResult = 93029211;
        assertEquals(expectedResult, t1.hashCode());
        assertEquals(t1.hashCode(), t2.hashCode());
    }
}
