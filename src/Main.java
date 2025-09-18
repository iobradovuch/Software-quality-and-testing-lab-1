public class Main {
    public static void main(String[] args) {
        HumanBMI human = new HumanBMI(80, 1.52);
        System.out.println("BMI: " + human.getBmi());
        System.out.println("Result: " + human.getResult());
    }
}

class HumanBMI {
    private double weight;
    private double height;
    private double bmi;

    private static final double UNDERWEIGHT_BMI = 18.5;
    private static final double NORMAL_BMI = 25.0;
    private static final double OVERWEIGHT_BMI = 30.0;

    public HumanBMI(double weight, double height) {
        this.weight = weight;
        this.height = height;
        calculateBmi();
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
        calculateBmi();
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
        calculateBmi();
    }

    public double getBmi() {
        return bmi;
    }

    private void calculateBmi() {
        bmi = weight / (height * height);
    }

    public String getResult() {
        if (bmi < UNDERWEIGHT_BMI) {
            return "Deficit";
        } else if (bmi < NORMAL_BMI) {
            return "Norm";
        } else if (bmi < OVERWEIGHT_BMI) {
            return "Warning!";
        } else {
            return "Fat";
        }
    }

    @Override
    public String toString() {
        return String.format(
                "Weight: %.2f, Height: %.2f, BMI: %.2f, Result: %s",
                weight, height, bmi, getResult()
        );
    }
}
