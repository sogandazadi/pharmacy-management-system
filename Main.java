import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<User> UserList = new ArrayList<>();
    static ArrayList<Goods> GoodList = new ArrayList<>();
    static User loggedInUser; //to know which user have logged in
    static CartItems cart = new CartItems();
    static Goods goods = new Goods();
    static ArrayList<Buying> BuyingList = new ArrayList<>();
    static ArrayList<String> BuyCart = new ArrayList<>();

    public static void main(String[] args) {
        Menu();
    }

    public static void Menu() { //first and main menu that everyone can see
        System.out.println("*******************************************");
        System.out.println("*        * Welcome my dear *              *");
        System.out.println("*      Wish you enjoy your time           *");
        System.out.println("*******************************************");
        System.out.println("*    First, Select what you want to do    *\n");
        System.out.println("--------------------------");
        System.out.println("1 . Login ");
        System.out.println("--------------------------");
        System.out.println("2 . Create An Account   ");
        System.out.println("--------------------------");
        System.out.println("3 . Exit  ");
        System.out.println("--------------------------");
        String selection = sc.next();
        switch (selection) {
            case "1":
                Login();
            case "2":
                Register();
            case "3":
                return;
            default:
                System.out.println("+ Enter Correct Number +\n");
                Menu();
        }

    }


    public static boolean isUniqueUsername(String username) { //to pass value to adduser method for checking username that already exist or not

        for (User user : UserList) {
            if (username.equals(user.getUsername()))
                return false;

        }
        return true;
    }

    public static boolean isValidPhoneNumber(String phoneNumber) {  //to pass value to check phonenumber method for checking that it is valid or not
        return phoneNumber.startsWith("09") && phoneNumber.matches("[0-9]+") && phoneNumber.length() == 11;
    }

    public static boolean isValidPassword(String password) {//to pass value to check password method for checking that it is valid or not
        String pattern = "^(?=.*[0-9])"+ "(?=.*[a-z])"+ "(?=.*[A-Z])"+ "(?=.*[!@#$%*])"+ "(.{8,20})$";
        Pattern p=Pattern.compile(pattern);
        Matcher m = p.matcher(password);
        return m.matches();
    }

    public static boolean isValidUserName(String username) {//to pass value to check username method for checking that it is valid or not
        String pattern = "^[A-Za-z0-9]"+ "{8,20}$";
        Pattern p=Pattern.compile(pattern);
        Matcher m = p.matcher(username);
        return m.matches();
    }

    public static void ShowGoods() { //for showing all objects
        for (int i = 0; i < GoodList.size(); i++) {
            System.out.print("Code : ");
            System.out.println(GoodList.get(i).getCode());
            System.out.print("Name : ");
            System.out.println(GoodList.get(i).getName());
            System.out.print("Production Date : ");
            System.out.println(GoodList.get(i).getDate());
            System.out.print("Price : ");
            System.out.println(GoodList.get(i).getPrice());
            System.out.print("Stock : ");
            System.out.println(GoodList.get(i).getStock());
            System.out.print("---------------------------\n");
        }
        System.out.print("1 For Back, Other For Logout : ");
        String select = sc.next();
        switch (select){
            case "1":
                if (loggedInUser.getRole().equals(Role.seller))
                    SellerMenu();
                else if(loggedInUser.getRole().equals(Role.customer))
                    CustomerMenu();
            default:
                Menu();
        }
    }


        public static void Register () {
            String username, password, name, lastname, phoneNumber;
            Role role = null;
            System.out.println("* Please specify your role *        \n");
            System.out.println("--------------------------");
            System.out.println("1 . Seller                ");
            System.out.println("--------------------------");
            System.out.println("2 . Customer              ");
            System.out.println("--------------------------");
            System.out.println("3 . Back                  ");
            System.out.println("--------------------------");
            String select = sc.next();
            switch (select) {
                case "1":
                    role = Role.seller;
                    break;
                case "2":
                    role = Role.customer;
                    break;
                case "3":
                    Menu();
                default:
                    System.out.println("+ Enter Correct Number\n");
                    Register();

            }

            while (true) {
                System.out.print("Username : ");
                username = sc.next();
                if (isUniqueUsername(username))
                {
                    if (isValidUserName(username))
                        break;
                    else
                        System.out.println("\n+ Your username must have only latin chars and numbers and be at least 8 and uttermost 20  +\n");
                }
                else
                    System.out.println("\n* This Username Is Already Exist *\n");
            }
            while (true) {
                System.out.print("Password : ");
                password = sc.next();
                if (isValidPassword(password))
                    break;
                else
                    //break;
                    System.out.println("\n* Attention : Your password must have at least one (lowercase char & uppercase char & special symbol among (* % $ # @ !) and its length be 8 or more *\n");
            }
            System.out.print("Name : ");
            name = sc.next();
            System.out.print("Last name : ");
            lastname = sc.next();
            while (true) {
                System.out.print("PhoneNumber : ");
                phoneNumber = sc.next();
                if (isValidPhoneNumber(phoneNumber)) {
                    System.out.println("\n* Your Registration Has Been Successfully Completed * \n");
                    UserList.add(new User(role, username, password, name, lastname, phoneNumber));
                    Menu();
                } else {
                    System.out.println("\n+ Wrong phone number, Try again +\n");
                }
            }
        }
        public static int isValidCode ( int code){ //validation code of object
            for (int i = 0; i < GoodList.size(); i++) {
                if (code == GoodList.get(i).getCode())
                    return i;
            }
            return -1;
        }
        public static String Date () //date of buying or creating object
        {
            LocalDateTime now = LocalDateTime.now();
            return now.format(DateTimeFormatter.ofPattern("yyyy/12/dd - hh:mm:ss"));
        }
        public static void DeleteGoods ( int code){
            int index;
            index = isValidCode(code);
            if (index == -1)
                System.out.println("\n+ This Object Does Not Exist +\n");
            else {
                GoodList.remove(index);
                System.out.println("*The Object Deleted Successfully*\n");
            }
        }
        public static void ChangeInfo () {//change information of object(only for seller)
        try {
            int code, index, newCode, newNumber;
            String newName, newDate;
            long newPrice;
            System.out.print("Code of object : ");
            while (true) {
                code = sc.nextInt();
                index = isValidCode(code);
                if (index == -1) {
                    System.out.println("* This Object Does Not Exist *\n");
                    SellerMenu();
                } else {
                    System.out.println("\n* What do you want to edit : ");
                    System.out.println("|+++++++++++++++++++++++++++++++++++|");
                    System.out.println("|     1 . Name                      |");
                    System.out.println("|+++++++++++++++++++++++++++++++++++|");
                    System.out.println("|     2 . Price                     |");
                    System.out.println("|+++++++++++++++++++++++++++++++++++|");
                    System.out.println("|     3 . Stock                     |");
                    System.out.println("|+++++++++++++++++++++++++++++++++++|");
                    System.out.println("|     4 . Back                      |");
                    System.out.println("|+++++++++++++++++++++++++++++++++++|");
                    System.out.println("|     5 . Logout                    |");
                    System.out.println("|+++++++++++++++++++++++++++++++++++|");

                    String select = sc.next();
                    switch (select) {
                        case "1":
                            System.out.print("New Name : ");
                            newName = sc.next();
                            GoodList.get(index).setName(newName);
                            System.out.println("\n+ Name Edited Successfully +");
                            SellerMenu();
                            break;
                        case "2":
                            System.out.print("New Price : ");
                            newPrice = sc.nextLong();
                            GoodList.get(index).setPrice(newPrice);
                            System.out.println("\n+ Price Edited Successfully +");
                            SellerMenu();
                            break;
                        case "3":
                            System.out.println("New Amount Of Stock :");
                            newNumber = sc.nextInt();
                            GoodList.get(index).setStock(newNumber);
                            System.out.println("\n+ Stock Edited Successfully +");
                            SellerMenu();
                            break;
                        case "4":
                            SellerMenu();
                            break;
                        case "5":
                            Menu();
                            break;
                        default:
                            System.out.println("+ Enter Correct Number\n");
                            ChangeInfo();
                            break;
                    }
                }
            }
        }
        catch (Exception exception){
            System.out.println("\n+ Something went wrong +\n");
            ChangeInfo();
        }
        }

        public static void PurchasedNumber () {
        Menu();
        }

        public static int generateRandomInt () { //for generating 6 digit random number
            int n = 6;
            int min = (int) Math.pow(10, n - 1);
            int max = (int) Math.pow(10, n) - 1;
            Random random = new Random();
            return min + random.nextInt((max - min) + 1);
        }

        public static void SellerMenu () {
        try {
            int code;
            System.out.println("\n|-------------------------------------------------------|");
            System.out.println("|   1 . Add Object                                      |");
            System.out.println("|-------------------------------------------------------|");
            System.out.println("|   2 . Delete Object                                   |");
            System.out.println("|-------------------------------------------------------|");
            System.out.println("|   3 . List of Objects                                 |");
            System.out.println("|-------------------------------------------------------|");
            System.out.println("|   4 . Change Information Of An Object                 |");
            System.out.println("|-------------------------------------------------------|");
            System.out.println("|   5 . The Number Of Times Each Item Was Purchased     |");
            System.out.println("|-------------------------------------------------------|");
            System.out.println("|   6 . Logout                                          |");
            System.out.println("|-------------------------------------------------------|");
            String select = sc.next();
            switch (select) {
                case "1":
                    System.out.print("Name : ");
                    String name = sc.next();
                    System.out.print("Price : ");
                    long price = sc.nextLong();
                    System.out.print("Stock : ");
                    int number = sc.nextInt();
                    System.out.print("Code : ");
                    code = generateRandomInt();
                    System.out.println(code);
                    System.out.print("Date Of Manufacturing : ");
                    String date = Date();
                    System.out.println(Date());
                    Goods goods = new Goods(code, name, date, price, number);
                    GoodList.add(goods);
                    System.out.println("\n+ Object Added Successfully +");
                    SellerMenu();
                    break;
                case "2":
                    System.out.print("Code : ");
                    code = sc.nextInt();
                    DeleteGoods(code);
                    SellerMenu();
                    break;
                case "3":
                    ShowGoods();
                    SellerMenu();
                    break;
                case "4":
                    ChangeInfo();
                    break;
                case "5":
                    PurchasedNumber();
                    break;
                case "6":
                    Menu();
                    break;
                default:
                    System.out.println("+ Please Enter Correct Number\n");
                    SellerMenu();
                    break;

            }


        }
        catch (Exception exception){
            System.out.println("\n+ Something went wrong +\n");
            SellerMenu();
        }

        }
    public static int checkCode ( int code) //for checking that object is already in users cart or not
    {
        for (int i = 0; i < loggedInUser.getCart().size(); i++) {
            if (code == loggedInUser.getCart().get(i).getGoods().getCode())
                return i;
        }
        return -1;
    }
        public static void AddCartsGoods () { //add object to users cart
        try {
            ShowGoods();
            int code, index, count,count1,index1;
            while (true) {
                System.out.print("Code Of Object : ");
                code = sc.nextInt();
                index = isValidCode(code);
                index1=checkCode(code);
                if(index == -1) {
                    System.out.println("\n+ The Object With This Code Does Not Exist +\n");
                    CustomerMenu();
                    break;
                }
                else {
                    if (index1 !=-1) {
                        System.out.println("\n+ You already have this object in your cart +\n");
                        System.out.println("How many of this object do you want to add : ");
                        count = sc.nextInt();
                        count1 = count + loggedInUser.getCart().get(index).getCount();
                        if(count1>GoodList.get(index).getStock()){
                            System.out.println("\n+ This Object is not available as much as you want +\n");
                            CustomerMenu();
                            break;
                        }
                        else {
                            loggedInUser.getCart().get(index).setCount(count1);
                            System.out.println("\n+ Object Added Successfully +\n");
                            CustomerMenu();
                            break;
                        }
                    }
                    else {
                        System.out.print("How many of this object do you want to add : ");
                        count = sc.nextInt();
                        if (count>GoodList.get(index).getStock()){
                            System.out.println("\n+ This Object is not available as much as you want +\n");
                            CustomerMenu();
                            break;
                        }
                        else{
                            loggedInUser.getCart().add(new CartItems(GoodList.get(index), count));
                            System.out.println("\n+ Object Added Successfully +\n");
                            CustomerMenu();
                            break;
                        }
                    }
                }
            }
        }
        catch (Exception exception){
            System.out.println("\n+ Something went wrong +\n");
            AddCartsGoods();
        }

    }


        public static void DeleteCartsGoods () { //delete object from users cart
        try {
            ShowCart();
            int code, index, count, count1,index2;
            while (true) {
                System.out.print("Code : ");
                code = sc.nextInt();
                index = isValidCode(code);
                index2= checkCode(code);
                if (index == -1) {
                    System.out.print("\n+ The Object With This Code Does Not Exist +\n");
                    CustomerMenu();
                    break;
                }
                else {
                    if (index2!=-1) {
                        System.out.print("\n+ How many of this Object do you want to remove : ");
                        count = sc.nextInt();
                        count1 = loggedInUser.getCart().get(index).getCount() - count;
                        if (count1 > 0) {
                            loggedInUser.getCart().get(index).setCount(count1);
                            System.out.print("\n+ Editing Completed Successfully +\n");
                            CustomerMenu();
                            break;
                        }
                        else if (count1 == 0) {
                            loggedInUser.getCart().remove(index);
                            System.out.print("\n+ Object deleted Successfully +\n");
                            CustomerMenu();
                            break;
                        }
                        else
                        {
                            System.out.print("\n+ Something went wrong, Please try again + \n\n");
                            DeleteCartsGoods();
                            break;
                        }
                    }
                    else {
                        System.out.println("\n+ The object does not exist in your cart +\n");
                        DeleteCartsGoods();
                        break;
                    }

                }
            }
        }
        catch (Exception exception){
            System.out.println("\n+ Something went wrong +\n");
            DeleteCartsGoods();
        }

    }
        public static void ChargeAccount () { //increasing user account balance
        try {
            long money1;
            System.out.print("How much do you want to increase your account balance : ");
            long newMoney = sc.nextLong();
            money1 = loggedInUser.getBankAccount().getMoney();
            loggedInUser.getBankAccount().setMoney(money1 + newMoney);
            System.out.println("\n* Operation completed successfully *\n");
            CustomerMenu();
        }
         catch (Exception exception){
             System.out.println("\n+ Something went wrong +\n");
             ChargeAccount();
         }
        }

        public static void AccountInfo () { //users account information
            String select;
            System.out.print("Role : ");
            System.out.print(loggedInUser.getRole());
            System.out.print("\nUsername : ");
            System.out.print(loggedInUser.getUsername());
            System.out.print("\nPassword : ");
            System.out.print(loggedInUser.getPassword());
            System.out.print("\nName : ");
            System.out.print(loggedInUser.getLastname());
            System.out.print("\nLastName : ");
            System.out.print(loggedInUser.getLastname());
            System.out.print("\nPhone Number : ");
            System.out.print(loggedInUser.getPhoneNumber());
            System.out.print("\nBank Account Balance : ");
            System.out.print(loggedInUser.getBankAccount().getMoney());
            System.out.print("\n----------------------------------------------------");
            System.out.print("\n1 for Going Back, 2 for Logout, Other for Exit : ");
            select = sc.next();
            switch (select) {
                case "1":
                    CustomerMenu();
                    break;
                case "2":
                    Menu();
                    break;
                default:
                    return;
            }
        }
        public static void SearchGoods () { //searching for specific object with its code or name
            System.out.println(" What do you want to search with : \n");
            System.out.println("+++++++++++++++++++++++++++++++++++++");
            System.out.println("+     1 . Name of object            +");
            System.out.println("+++++++++++++++++++++++++++++++++++++");
            System.out.println("+     2 . Code of object            +");
            System.out.println("+++++++++++++++++++++++++++++++++++++");
            System.out.println("+     3 . Back                      +");
            System.out.println("+++++++++++++++++++++++++++++++++++++");
            System.out.println("+     4 . Logout                    +");
            System.out.println("+++++++++++++++++++++++++++++++++++++");
            String select = sc.next();
            switch (select) {
                case "1":
                    System.out.print("Enter name : ");
                    String name = sc.next();
                    for (int i = 0; i < GoodList.size(); i++) {
                        if (name.equals(GoodList.get(i).getName())) {
                            System.out.print("Code : ");
                            System.out.println(GoodList.get(i).getCode());
                            System.out.print("Name : ");
                            System.out.println(GoodList.get(i).getName());
                            System.out.print("Date of manufacture : ");
                            System.out.println(GoodList.get(i).getDate());
                            System.out.print("Price : ");
                            System.out.println(GoodList.get(i).getPrice());
                            System.out.print("Stock : ");
                            System.out.println(GoodList.get(i).getStock());
                            System.out.print("\n1 for Back,Other for Logout : ");
                            String choose = sc.next();
                            switch (choose) {
                                case "1":
                                    CustomerMenu();
                                    break;
                                default:
                                    Menu();
                                    break;

                            }
                        }
                    }
                    System.out.println("Sorry, There is no object with the name that you search\n");
                    CustomerMenu();
                    break;
                case "2":
                    System.out.print("Enter Code : ");
                    int code = sc.nextInt();
                    for (int i = 0; i < GoodList.size(); i++) {
                        if (code == GoodList.get(i).getCode()) {
                            System.out.print("Code : ");
                            System.out.println(GoodList.get(i).getCode());
                            System.out.print("Name : ");
                            System.out.println(GoodList.get(i).getName());
                            System.out.print("Date of manufacture : ");
                            System.out.println(GoodList.get(i).getDate());
                            System.out.print("Price : ");
                            System.out.println(GoodList.get(i).getPrice());
                            System.out.print("Stock : ");
                            System.out.println(GoodList.get(i).getStock());
                            System.out.print("\n1 For Back, Other For Logout : ");
                            String choose = sc.next();
                            switch (choose) {
                                case "1":
                                    CustomerMenu();
                                    break;
                                default:
                                    Menu();
                                    break;

                            }
                        }
                    }
                    System.out.println("Sorry, There is no object with the name that you search\n");
                    CustomerMenu();
                    break;
                case "3":
                    CustomerMenu();
                    break;
                case "4":
                    Menu();
                    break;
                default:
                    SearchGoods();
            }
        }

        public static void ShowCart () { //show all users cart items
            for (int i = 0; i < loggedInUser.getCart().size(); i++) {
                System.out.print("Name : ");
                System.out.println(loggedInUser.getCart().get(i).getGoods().getName());
                System.out.print("Code : ");
                System.out.println(loggedInUser.getCart().get(i).getGoods().getCode());
                System.out.print("Price : ");
                System.out.println(loggedInUser.getCart().get(i).getGoods().getPrice());
                System.out.print("Date of manufacture : ");
                System.out.println(loggedInUser.getCart().get(i).getGoods().getDate());
                System.out.print("Stock : ");
                System.out.println(loggedInUser.getCart().get(i).getGoods().getStock());
                System.out.print("The number you added to your cart : ");
                System.out.println(loggedInUser.getCart().get(i).getCount());
                System.out.println("-----------------------------------------");
            }
            System.out.println("1 For Back, Other For Logout : ");
            String select = sc.next();
            switch (select){
                case "1":
                    if (loggedInUser.getRole().equals(Role.seller))
                        SellerMenu();
                    else if(loggedInUser.getRole().equals(Role.customer))
                        CustomerMenu();
                default:
                    Menu();
            }
        }
        public static void BuyCart () { //buy all cart items
        try {
            ShowCart();
            long money = 0, money1;
            System.out.println("\n+ Do you approve the purchase of all your cart objects \n");
            System.out.println("1 . Yes");
            System.out.println("2 . No ");
            String select = sc.next();
            for (int i = 0; i < loggedInUser.getCart().size(); i++) {
                money = money + loggedInUser.getCart().get(i).getGoods().getPrice();
            }
            switch (select) {
                case "1":
                    if (loggedInUser.getBankAccount().getMoney() >= money) {
                        ArrayList<CartItems> Cart = (ArrayList<CartItems>) loggedInUser.getCart().clone();
                        BuyingList.add(new Buying(Date(), Cart, loggedInUser));
                        loggedInUser.getCart().clear();
                        money1 = loggedInUser.getBankAccount().getMoney() - money;
                        loggedInUser.getBankAccount().setMoney(money1);
                        System.out.print("\n+ Your purchase completed successfully +\n");
                        String time = Date();
                        BuyCart.add(time);
                        CustomerMenu();
                        break;
                    }
                    else
                        System.out.print("\n+ Your Account Balance Is Not Enough +\n");
                    CustomerMenu();
                    break;
                case "2":
                    CustomerMenu();
                    break;
                default:
                    System.out.print("\n+ Enter carefully +\n");
                    BuyCart();
                    break;
            }
        }
        catch (Exception exception){
            System.out.println("\n+ Something went wrong +\n");
            BuyCart();
        }

        }

        public static void BuyDate () {
            for (int i = 0; i < BuyCart.size(); i++) {
                System.out.println(BuyCart);
            }
            System.out.println();
            System.out.println();
            CustomerMenu();
        }


        public static void CustomerMenu () {
            System.out.println("**************************************************");
            System.out.println("*      1  . Add Object To Your Cart              *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      2  . Delete Object From Your Cart         *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      3  . See Your Cart                        *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      4  . Charge Your Account                  *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      5  . Account Information                  *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      6  . Search For Object                    *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      7  . List of Objects                      *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      8  . Buy All Cart Items                   *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      9  . Date Of Your Purchases               *");
            System.out.println("*------------------------------------------------*");
            System.out.println("*      10 . Logout                               *");
            System.out.println("**************************************************");
            String select = sc.next();
            switch (select) {
                case "1":
                    AddCartsGoods();
                    break;
                case "2":
                    DeleteCartsGoods();
                    break;
                case "3":
                    ShowCart();
                    break;
                case "4":
                    ChargeAccount();
                    break;
                case "5":
                    AccountInfo();
                    break;
                case "6":
                    SearchGoods();
                    break;
                case "7":
                    ShowGoods();
                    break;
                case "8":
                    BuyCart();
                    break;
                case "9":
                    BuyDate();
                    break;
                case "10":
                    Menu();
                    break;
                default:
                    System.out.println("+ Enter Correct Number");
                    CustomerMenu();
            }

        }

        public static void Login () {
            String password, username;
            System.out.print("Username : ");
            username = sc.next();
            System.out.print("Password : ");
            password = sc.next();
            for (int i = 0; i < UserList.size(); i++)
            {
                if (username.equals(UserList.get(i).getUsername()) && password.equals(UserList.get(i).getPassword()))
                {
                    loggedInUser = UserList.get(i);

                }
            }
            if (loggedInUser == null){
                System.out.println("\n+ Your password or your username is not correct +\n");
                System.out.print("Press 1 For Login, Other For Back To Menu : ");
                String select = sc.next();
                switch (select) {
                    case "1":
                        Login();
                        break;
                    default:
                        Menu();
                        break;
                }
            }
            else if (loggedInUser.getRole().equals(Role.customer)) {
                CustomerMenu();
            }
            else if(loggedInUser.getRole().equals(Role.seller))
            {
                SellerMenu();
            }
        }
}