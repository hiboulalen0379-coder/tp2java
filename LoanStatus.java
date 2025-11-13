import java.util.*;
public enum LoanStatus {
    ONGOING,   
    RETURNED,  
    LATE;      
    public boolean isActive() {
        return this == ONGOING || this == LATE;
    }
    public boolean canTransitionTo(LoanStatus next) {
        return this != RETURNED; 
    }
}