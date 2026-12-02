package com.practice;
import org.junit.jupiter.api.Test;



import static org.junit.jupiter.api.Assertions.assertTrue;

public class VotingEligibilityTest {
    @Test
    void age18ShouldBeEligible(){
        VotingEligibility checker = new VotingEligibility();
        boolean result = checker.isEligible(18);
        assertTrue(result);

    }

    
}
