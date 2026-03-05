import java.util.Scanner;

public class Calendar_2026_Calculator_short 
{
    public static void main(String[] args) 
    {
        try (Scanner read = new Scanner(System.in)) 
        {
            System.out.println("Hello");
            System.out.println("Welcome to 2026 Calendar");
            System.out.println();
            while (true) 
            {
                System.out.println("Type month (1-12)");
                int month = read.nextInt();
                System.out.println();
                System.out.println("Type date");
                int date = read.nextInt();
                read.nextLine();
                // january
                if (month == 1) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 31) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in January are 31");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // february
                else if (month == 2) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 28) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in February are 28");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // march
                else if (month == 3) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 31) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in March are 31");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // april
                else if (month == 4) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 30) 
                    {
                        if (date % 7 == 1)
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        System.out.println();
                    }
                    else 
                    {
                        System.out.println("Maximum days in April are 30");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // may
                else if (month == 5) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 31) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in May are 31");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // june
                else if (month == 6) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 30) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in June are 30");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // july
                else if (month == 7) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 31) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in July are 31");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // augest
                else if (month == 8) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 31) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Friday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in Augest are 31");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // september
                else if (month == 9) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 30) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Monday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in September are 30");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // october
                else if (month == 10) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 31) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in October are 31");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // november
                else if (month == 11) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 30) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 2)
                        {
                            System.out.println("Day = Monday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in November are 30");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // december
                else if (month == 12) 
                {
                    System.out.println();
                    if (date >= 1 && date <= 31) 
                    {
                        if (date % 7 == 1) 
                        {
                            System.out.println("Day = Tuesday");
                        }
                        if (date % 7 == 2) 
                        {
                            System.out.println("Day = Wednesday");
                        }
                        if (date % 7 == 3) 
                        {
                            System.out.println("Day = Thursday");
                        }
                        if (date % 7 == 4) 
                        {
                            System.out.println("Day = Friday");
                        }
                        if (date % 7 == 5) 
                        {
                            System.out.println("Day = Saturday");
                        }
                        if (date % 7 == 6) 
                        {
                            System.out.println("Day = Sunday");
                        }
                        if (date % 7 == 0) 
                        {
                            System.out.println("Day = Monday");
                        }
                        System.out.println();
                    } 
                    else 
                    {
                        System.out.println("Maximum days in December are 31");
                        System.out.println("Try again");
                        System.out.println();
                    }
                }
                // else case
                else 
                {
                    System.out.println();
                    System.out.println("Incorrect input Maximum months in a year are 12");
                    System.out.println("Try again");
                    System.out.println();
                }
                System.out.println("If you want to leave calander then type exit");
                System.out.println("Otherwise type any other key");
                String ans=read.nextLine();
                System.out.println();
                if(ans.equalsIgnoreCase("exit"))
                {
                    System.out.println("Thank you");
                    System.out.println("Bye");
                    System.out.println();
                    break;
                }
            }
        }
    }
}