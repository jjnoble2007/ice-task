//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
String[] Quarters = {"Q1","Q2","Q3","Q4"};
String[] brands = {"Nike", "Adidas", "Reebok"};
int[][] salesData = {
        {100, 150, 70},
        {88, 92, 103},
        {75, 45, 90},
        {65,95,175}
};
    System.out.println("Ultimate Shoe Sales");
    System.out.println("--------------------------------");
    System.out.printf("%-15s%-15s%-15s%-15s\n", "Quarter", "Nike", "Adidas", "Reebok");
    System.out.println("--------------------------------");

    for (int i = 0; i < salesData.length; i++ ) {
        System.out.printf("%-15s%-15s%-15s%-15s\n",
        Quarters[i], salesData[i][0],salesData[i][1], salesData[i][2]);
    }
    System.out.println("--------------------------------");
    int Niketotal = 0, Adidastotal = 0, Reeboktotal = 0;

    int Nikemin = salesData[0][0], Nikemax = salesData[0][0];
    int Adidasmin = salesData[0][1], Adidasmax = salesData[0][1];
    int Reebokmin = salesData[0][2], Reebokmax = salesData[0][2];

    for (int i = 0; i < salesData.length; i++) {
        Niketotal += salesData[i][0];
        if (salesData[i][0] < Nikemin) Nikemin = salesData[i][0];
        if (salesData[i][0] > Nikemin) Nikemax = salesData[i][0];

        Adidastotal += salesData[i][1];
        if (salesData[i][1] < Adidasmin) Adidasmin = salesData[i][1];
        if (salesData[i][1] > Adidasmax) Adidasmax = salesData[i][1];

        Reeboktotal += salesData[i][2];
        if (salesData[i][2] < Reebokmin) Reebokmin = salesData[i][2];
        if (salesData[i][2] > Reebokmax) Reebokmax = salesData[i][2];
    }
    double Nikeavg = (double) Niketotal / salesData.length;
    double Adidasavg = (double) Adidastotal / salesData.length;
    double Reebokavg = (double) Reeboktotal / salesData.length;

    System.out.printf("%-15s%-15s%-15s%-15s\n", "Total: ", Niketotal, Adidastotal, Reeboktotal);
    System.out.printf("%-15s%-15s%-15s%-15s\n", "Average: ", Nikeavg, Adidasavg, Reebokavg);
    System.out.printf("%-15s%-15s%-15s%-15s\n", "Min: ", Nikemin, Adidasmin, Reebokmin);
    System.out.printf("%-15s%-15s%-15s%-15s\n", "Max: ", Nikemax, Adidasmax, Reebokmax);

    System.out.println("--------------------------------");





}
