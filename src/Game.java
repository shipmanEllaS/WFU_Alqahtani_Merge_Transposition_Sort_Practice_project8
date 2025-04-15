/**********************************************************************************************
 * @file : Game.java
 * @description : Stores information from the file "vgsales.csv" as individual Game objects.
 * @author : Ella Shipman
 * @date : 26 February 2025
 *********************************************************************************************/

public class Game {
    private int ranking;
    private String name;
    private String console;
    private int year;
    private String genre;
    private String publisher;
    private double NA_sales;
    private double EU_sales;
    private double JP_sales;
    private double other_sales;
    private double global_sales;

    /*  --------------------------------------------------------------------------------------
     *   Default Constructor
     */
    public Game() {
        ranking = -1;
        name = "null";
        console = "null";
        year = -1;
        genre = "null";
        publisher = "null";
        NA_sales = -1;
        EU_sales = -1;
        JP_sales = -1;
        other_sales = -1;
        global_sales = -1;
    }

    /*  --------------------------------------------------------------------------------------
     *   Parameterized Constructor
     */
    public Game (int rank, String title, String platform, int year, String genre, String publisher,
                 double NA_val, double EU_val, double JP_val, double other_val, double global_val) {
        ranking = rank;
        name = title;
        console = platform;
        this.year = year;
        this.genre = genre;
        this.publisher = publisher;
        NA_sales = NA_val;
        EU_sales = EU_val;
        JP_sales = JP_val;
        other_sales = other_val;
        global_sales = global_val;
    }

    /*  --------------------------------------------------------------------------------------
     *   Copy Constructor
     */
    public Game(Game g) {
        ranking = g.getRanking();
        name = g.getName();
        console = g.getConsole();
        year = g.getYear();
        genre = g.getGenre();
        publisher = g.getPublisher();
        NA_sales = g.getNASales();
        EU_sales = g.getEUSales();
        JP_sales = g.getJPSales();
        other_sales = g.getOtherSales();
        global_sales = g.getGlobalSales();
    }

    /*  --------------------------------------------------------------------------------------
     *   toString - Converts the object to one string. Returns a string.
     */
    @Override
    public String toString() {
        return "(" + ranking + ", " + name + ", " + console + ", " + year + ", " + genre + ", " + publisher + ", " +
                NA_sales + ", " + EU_sales + ", " + JP_sales  + ", " + other_sales + ", " + global_sales + ")";
    }

    /*  --------------------------------------------------------------------------------------
     *   Setters and getters for ranking, name, console, year released, genre, publisher,
     *   North American sales, European sales, Japanese sales, other sales, and global
     *   sales.
     */
    public void setRanking(int ranking) { this.ranking = ranking;}
    public int getRanking() { return ranking;}

    public void setName(String name) { this.name = name;}
    public String getName() { return name;}

    public void setConsole(String console) { this.console = console;}
    public String getConsole() { return console;}

    public void setYear(int year) { this.year = year;}
    public int getYear() { return year;}

    public void setGenre(String genre) { this.genre = genre;}
    public String getGenre() { return genre;}

    public void setPublisher(String publisher) { this.publisher = publisher;}
    public String getPublisher() { return publisher;}

    public void setNASales(int sales) { NA_sales = sales;}
    public double getNASales() { return NA_sales;}

    public void setEUSales(int sales) { EU_sales = sales;}
    public double getEUSales() { return EU_sales;}

    public void setJPSales(int sales) { JP_sales = sales;}
    public double getJPSales() { return JP_sales;}

    public void setOtherSales(int sales) { other_sales = sales;}
    public double getOtherSales() { return other_sales;}

    public void setGlobalSales(int sales) { global_sales = sales;}
    public double getGlobalSales() { return global_sales;}
}
