// Implement class StepTracker

public class StepTracker {
    private int dailyGoal = 0;
    private int progress = 0;
    public StepTracker(int goal) {
        this.dailyGoal = goal;
    }

    public int addSteps(int count) {
        if(count>0){
        progress+=count;
        return progress;
        }
        return progress;
    }

    public int steps() {
        return progress;
    }

    public int goal() {
        return dailyGoal;
    }

    public int remaining() {
        if(dailyGoal>progress){
        return dailyGoal-progress;
        }
        return 0;
    }

    public boolean goalReached() {
        if(dailyGoal<=progress){
            return true;
        }
        return false;
    }

    public int percentComplete() {
        int percent = (progress*100)/dailyGoal;
        if(percent>100)return 100;
        return percent;
    }

    public String summary() {
        if(goalReached())
        return progress+" of "+dailyGoal+" steps, goal reached";
        
        return progress+" of "+dailyGoal+" steps, "+remaining()+" to go";
    }
    public static void main(String[] args) {
        StepTracker obj = new StepTracker(10000);
        System.out.println(obj.addSteps(-4000));
        System.out.println(obj.steps());
        System.out.println(obj.remaining());
        System.out.println(obj.percentComplete());
        System.out.println(obj.goalReached());
        System.out.println(obj.summary());
    }

}

/**
 * Your StepTracker object will be instantiated and called as such:
 * StepTracker obj = new StepTracker(goal);
 * int param_1 = obj.addSteps(count);
 * int param_2 = obj.steps();
 * int param_3 = obj.goal();
 * int param_4 = obj.remaining();
 * boolean param_5 = obj.goalReached();
 * int param_6 = obj.percentComplete();
 * String param_7 = obj.summary();
 */