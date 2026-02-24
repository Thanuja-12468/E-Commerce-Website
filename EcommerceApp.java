package com.java;

import java.util.Scanner;

class Product {
    String name;
    String company;
    String category;
    String subCategory;
    String description;
    double price;

    Product(String name, String company, String category,
            String subCategory, String description, double price) {

        this.name = name;
        this.company = company;
        this.category = category;
        this.subCategory = subCategory;
        this.description = description;
        this.price = price;
    }
}


class SubCategory {
    String name;
    Product[] products;

    SubCategory(String name, Product[] products) {
        this.name = name;
        this.products = products;
    }
}

class MainCategory {
    String name;
    SubCategory[] subCategories;

    MainCategory(String name, SubCategory[] subCategories) {
        this.name = name;
        this.subCategories = subCategories;
    }
}

class Cart {
    Product[] items = new Product[100];
    int count = 0;

    void add(Product p) {
        items[count] = p;
        count++;
        System.out.println("\n✅ Product added to cart successfully!");
    }

    void displayBill() {
        double total = 0;
        System.out.println("\n------ BILL ------");
        for (int i = 0; i < count; i++) {
            System.out.println((i+1) + ". " + items[i].name + " - ₹" + items[i].price);
            total += items[i].price;
        }
        System.out.println("-------------------");
        System.out.println("Total Amount: ₹" + total);
    }
}

public class EcommerceApp {

    static Scanner sc = new Scanner(System.in);

    static MainCategory[] categories;
    static Cart cart = new Cart();
 // Color Codes
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE = "\u001B[34m";
    static final String PURPLE = "\u001B[35m";
    static final String CYAN = "\u001B[36m";


    public static void main(String[] args) {

    	    System.out.println(BLUE + "========================================" + RESET);
    	    System.out.println(GREEN + "   🛒 WELCOME TO SHOPPING APPLICATION   " + RESET);
    	    System.out.println(BLUE + "========================================" + RESET);

        setupCategories();
        mainMenu();
    }
    

    static void setupCategories() {
        // Electronics -> Subcategories -> Products (10 each)
        Product[] mobiles = {
            new Product("Samsung S23 Ultra", "Samsung", "12GB", "256GB", "Black", 120000),
            new Product("iPhone 15 Pro", "Apple", "8GB", "256GB", "Silver", 140000),
            new Product("OnePlus 12", "OnePlus", "12GB", "256GB", "Blue", 70000),
            new Product("Mi 14 Pro", "Xiaomi", "12GB", "256GB", "Green", 60000),
            new Product("Realme GT 5", "Realme", "12GB", "256GB", "Red", 45000),
            new Product("Vivo X100 Pro", "Vivo", "12GB", "256GB", "White", 65000),
            new Product("Oppo Find X7", "Oppo", "12GB", "256GB", "Black", 62000),
            new Product("Google Pixel 8", "Google", "8GB", "128GB", "Black", 65000),
            new Product("Samsung A54", "Samsung", "6GB", "128GB", "Blue", 25000),
            new Product("iPhone 14", "Apple", "6GB", "128GB", "Black", 90000)
        };

        Product[] laptops = {
            new Product("Dell Inspiron 15", "Dell", "8GB", "512GB", "Silver", 60000),
            new Product("HP Pavilion", "HP", "8GB", "1TB", "Black", 55000),
            new Product("Lenovo IdeaPad", "Lenovo", "8GB", "512GB", "Grey", 52000),
            new Product("MacBook Air M2", "Apple", "8GB", "256GB", "Silver", 120000),
            new Product("Acer Aspire 5", "Acer", "8GB", "512GB", "Black", 45000),
            new Product("Asus Vivobook", "Asus", "8GB", "512GB", "Blue", 50000),
            new Product("Dell XPS 13", "Dell", "16GB", "512GB", "White", 150000),
            new Product("HP Envy", "HP", "16GB", "1TB", "Silver", 90000),
            new Product("Lenovo ThinkPad", "Lenovo", "16GB", "512GB", "Black", 85000),
            new Product("MSI Modern 14", "MSI", "8GB", "512GB", "Grey", 70000)
        };

        Product[] headphones = {
            new Product("Sony WH-1000XM5", "Sony", "N/A", "N/A", "Black", 25000),
            new Product("Bose QC45", "Bose", "N/A", "N/A", "Silver", 23000),
            new Product("JBL Tune 760NC", "JBL", "N/A", "N/A", "Blue", 8000),
            new Product("Apple AirPods Max", "Apple", "N/A", "N/A", "Grey", 55000),
            new Product("Sennheiser HD 450BT", "Sennheiser", "N/A", "N/A", "Black", 12000),
            new Product("Boat Rockerz 510", "Boat", "N/A", "N/A", "Black", 2500),
            new Product("Sony WF-1000XM4", "Sony", "N/A", "N/A", "Black", 18000),
            new Product("Jabra Elite 75t", "Jabra", "N/A", "N/A", "Black", 12000),
            new Product("Samsung Galaxy Buds2", "Samsung", "N/A", "N/A", "White", 8000),
            new Product("Anker Soundcore", "Anker", "N/A", "N/A", "Black", 6000)
        };

        Product[] powerBanks = {
            new Product("Mi 20000mAh", "Xiaomi", "N/A", "20000mAh", "White", 2500),
            new Product("Ambrane 20000mAh", "Ambrane", "N/A", "20000mAh", "Black", 1800),
            new Product("Boat 10000mAh", "Boat", "N/A", "10000mAh", "Black", 1200),
            new Product("Realme 20000mAh", "Realme", "N/A", "20000mAh", "Grey", 2300),
            new Product("Portronics 10000mAh", "Portronics", "N/A", "10000mAh", "Black", 1500),
            new Product("Samsung 10000mAh", "Samsung", "N/A", "10000mAh", "White", 2500),
            new Product("Anker 20000mAh", "Anker", "N/A", "20000mAh", "Black", 3500),
            new Product("Ubon 10000mAh", "Ubon", "N/A", "10000mAh", "Black", 1000),
            new Product("Lenovo 20000mAh", "Lenovo", "N/A", "20000mAh", "Black", 3200),
            new Product("Mi 10000mAh", "Xiaomi", "N/A", "10000mAh", "Black", 1200)
        };
        
        Product[] mensWear = {
        	    new Product("Cotton Shirt","Levi's","Fashion","Men's Wear","Slim Fit",1999),
        	    new Product("Casual T-Shirt","Puma","Fashion","Men's Wear","Round Neck",999),
        	    new Product("Denim Jeans","Wrangler","Fashion","Men's Wear","Regular Fit",2499),
        	    new Product("Formal Shirt","Van Heusen","Fashion","Men's Wear","Slim Fit",1799),
        	    new Product("Chinos","Louis Philippe","Fashion","Men's Wear","Cotton",2299),
        	    new Product("Polo T-Shirt","Lacoste","Fashion","Men's Wear","Regular",3499),
        	    new Product("Hoodie","Adidas","Fashion","Men's Wear","Full Sleeve",2999),
        	    new Product("Sweatshirt","Nike","Fashion","Men's Wear","Printed",2599),
        	    new Product("Track Pants","Reebok","Fashion","Men's Wear","Slim Fit",1999),
        	    new Product("Blazer","Allen Solly","Fashion","Men's Wear","Single Breasted",4999)
        	};
        Product[] womensWear = {
        	    new Product("Floral Kurti","Biba","Fashion","Women's Wear","Cotton",1499),
        	    new Product("Anarkali Dress","Global Desi","Fashion","Women's Wear","Embroidered",2999),
        	    new Product("Saree","FabIndia","Fashion","Women's Wear","Silk Blend",3499),
        	    new Product("Top","ONLY","Fashion","Women's Wear","Casual",899),
        	    new Product("Jeans","Levi's","Fashion","Women's Wear","Skinny Fit",2499),
        	    new Product("Tunic","W for Women","Fashion","Women's Wear","Printed",1599),
        	    new Product("Skirt","H&M","Fashion","Women's Wear","Pleated",1899),
        	    new Product("Cardigan","Zara","Fashion","Women's Wear","Wool Blend",2799),
        	    new Product("Palazzo Set","Aurelia","Fashion","Women's Wear","Cotton",2199),
        	    new Product("Gown","AND","Fashion","Women's Wear","Evening Wear",4999)
        	};
        Product[] footwear = {
        	    new Product("Running Shoes","Nike","Fashion","Footwear","Mesh Upper",3999),
        	    new Product("Sneakers","Puma","Fashion","Footwear","Casual Wear",2999),
        	    new Product("Loafers","Bata","Fashion","Footwear","Leather",1999),
        	    new Product("Heels","Catwalk","Fashion","Footwear","Block Heel",2499),
        	    new Product("Sandals","Crocs","Fashion","Footwear","Slip-on",1799),
        	    new Product("Flip Flops","Sparx","Fashion","Footwear","Rubber Sole",699),
        	    new Product("Boots","Woodland","Fashion","Footwear","Ankle Length",4499),
        	    new Product("Sports Shoes","Reebok","Fashion","Footwear","Lightweight",3599),
        	    new Product("Slippers","Relaxo","Fashion","Footwear","Comfort Wear",499),
        	    new Product("Flat Sandals","Metro","Fashion","Footwear","Casual",1399)
        	};
        Product[] watches = {
        	    new Product("Analog Watch","Titan","Fashion","Watches","Leather Strap",2999),
        	    new Product("Chronograph","Fossil","Fashion","Watches","Steel Case",7999),
        	    new Product("Digital Watch","Casio","Fashion","Watches","Resin Band",2499),
        	    new Product("Smart Watch","Noise","Fashion","Watches","Bluetooth",3499),
        	    new Product("Analog Watch","Sonata","Fashion","Watches","Quartz",1999),
        	    new Product("Luxury Watch","Rado","Fashion","Watches","Automatic",49999),
        	    new Product("Fitness Band","Fitbit","Fashion","Watches","Tracker",5999),
        	    new Product("Dress Watch","Timex","Fashion","Watches","Minimal Design",2499),
        	    new Product("Kids Watch","Zoop","Fashion","Watches","Cartoon Theme",899),
        	    new Product("Premium Watch","Michael Kors","Fashion","Watches","Rose Gold",15999)
        	};
        Product[] furniture = {
        	    new Product("Sofa Set","Godrej Interio","Home & Decor","Furniture","3 Seater",25999),
        	    new Product("Dining Table","Ikea","Home & Decor","Furniture","6 Seater",18999),
        	    new Product("Office Chair","Featherlite","Home & Decor","Furniture","Ergonomic",6999),
        	    new Product("Bed Frame","Durian","Home & Decor","Furniture","Queen Size",14999),
        	    new Product("Bookshelf","Nilkamal","Home & Decor","Furniture","5 Tier",4999),
        	    new Product("TV Unit","Ikea","Home & Decor","Furniture","Wooden",7999),
        	    new Product("Wardrobe","Godrej","Home & Decor","Furniture","2 Door",11999),
        	    new Product("Coffee Table","HomeTown","Home & Decor","Furniture","Glass Top",4499),
        	    new Product("Recliner","Duroflex","Home & Decor","Furniture","Fabric",17999),
        	    new Product("Shoe Rack","Nilkamal","Home & Decor","Furniture","Compact",2999)
        	};
        Product[] lighting = {
        	    new Product("Ceiling Lamp","Philips","Home & Decor","Lighting","LED",1999),
        	    new Product("Desk Lamp","Wipro","Home & Decor","Lighting","Adjustable",1299),
        	    new Product("Floor Lamp","Ikea","Home & Decor","Lighting","Modern",3499),
        	    new Product("Wall Light","Havells","Home & Decor","Lighting","LED Fixture",1899),
        	    new Product("Fairy Lights","Eveready","Home & Decor","Lighting","Decorative",499),
        	    new Product("Pendant Light","Philips","Home & Decor","Lighting","Hanging",2499),
        	    new Product("Night Lamp","Syska","Home & Decor","Lighting","Plug-in",399),
        	    new Product("Chandelier","Jaquar","Home & Decor","Lighting","Crystal",9999),
        	    new Product("Tube Light","Bajaj","Home & Decor","Lighting","LED",899),
        	    new Product("Table Lamp","Philips","Home & Decor","Lighting","Touch Control",1599)
        	};
        Product[] curtains = {
        	    new Product("Window Curtains","Spaces","Home & Decor","Curtains","Set of 2",1999),
        	    new Product("Door Curtains","Raymond Home","Home & Decor","Curtains","Cotton",2499),
        	    new Product("Sheer Curtains","Cortina","Home & Decor","Curtains","Transparent",1799),
        	    new Product("Printed Curtains","Home Centre","Home & Decor","Curtains","Floral",1899),
        	    new Product("Blackout Curtains","Spaces","Home & Decor","Curtains","Polyester",2299),
        	    new Product("Velvet Curtains","Maspar","Home & Decor","Curtains","Luxurious",2999),
        	    new Product("Kids Curtains","Marvel","Home & Decor","Curtains","Cartoon",1499),
        	    new Product("Linen Curtains","Portico","Home & Decor","Curtains","Solid",2599),
        	    new Product("Decor Curtains","HomeTown","Home & Decor","Curtains","Designer",3199),
        	    new Product("Valance Set","Spaces","Home & Decor","Curtains","Set of 3",3499)
        	};
        Product[] decorItems = {
        	    new Product("Wall Clock","Ajanta","Home & Decor","Decor Items","Analog",999),
        	    new Product("Photo Frame Set","Ikea","Home & Decor","Decor Items","Set of 5",1499),
        	    new Product("Vase","Home Centre","Home & Decor","Decor Items","Ceramic",799),
        	    new Product("Mirror","Urban Ladder","Home & Decor","Decor Items","Round",2599),
        	    new Product("Wall Art","Art Street","Home & Decor","Decor Items","Canvas",1999),
        	    new Product("Showpiece","CraftVatika","Home & Decor","Decor Items","Metal",1299),
        	    new Product("Candle Holder","Decorlane","Home & Decor","Decor Items","Glass",699),
        	    new Product("Artificial Plant","Ikea","Home & Decor","Decor Items","Plastic",499),
        	    new Product("Table Clock","Ajanta","Home & Decor","Decor Items","Digital",899),
        	    new Product("Wall Hanging","CraftsVilla","Home & Decor","Decor Items","Fabric",1599)
        	};
        Product[] notebooks = {
        	    new Product("Single Line Notebook","Classmate","Stationery & Office","Notebooks","200 Pages",79),
        	    new Product("Long Book","Navneet","Stationery & Office","Notebooks","300 Pages",99),
        	    new Product("Spiral Notebook","Paperkraft","Stationery & Office","Notebooks","A5 Size",149),
        	    new Product("Drawing Book","Camlin","Stationery & Office","Notebooks","40 Sheets",129),
        	    new Product("Project Book","Classmate","Stationery & Office","Notebooks","100 Pages",99),
        	    new Product("Diary","Rubberband","Stationery & Office","Notebooks","Hard Cover",249),
        	    new Product("Graph Book","Apsara","Stationery & Office","Notebooks","60 Pages",59),
        	    new Product("Exam Pad","Oddy","Stationery & Office","Notebooks","A4 Size",89),
        	    new Product("Composition Book","Paperkraft","Stationery & Office","Notebooks","Ruled",129),
        	    new Product("Plain Notebook","Navneet","Stationery & Office","Notebooks","200 Pages",79)
        	};
        Product[] pens = {
        	    new Product("Gel Pen","Reynolds","Stationery & Office","Pens","Blue Ink",20),
        	    new Product("Ball Pen","Cello","Stationery & Office","Pens","Black Ink",10),
        	    new Product("Fountain Pen","Parker","Stationery & Office","Pens","Luxury",499),
        	    new Product("Marker Pen","Camlin","Stationery & Office","Pens","Permanent",30),
        	    new Product("Highlighter","Faber-Castell","Stationery & Office","Pens","Fluorescent",25),
        	    new Product("Sketch Pen Set","DomS","Stationery & Office","Pens","12 Colors",99),
        	    new Product("Stylus Pen","Wacom","Stationery & Office","Pens","Digital",799),
        	    new Product("Roller Pen","Pilot","Stationery & Office","Pens","Smooth Ink",149),
        	    new Product("Brush Pen","Tombow","Stationery & Office","Pens","Dual Tip",199),
        	    new Product("Calligraphy Pen","Camlin","Stationery & Office","Pens","Fine Tip",129)
        	};
        Product[] officeElectronics = {
        	    new Product("Printer","HP","Stationery & Office","Electronics","Ink Tank",6999),
        	    new Product("Monitor","Dell","Stationery & Office","Electronics","24 inch",10999),
        	    new Product("Keyboard","Logitech","Stationery & Office","Electronics","Wireless",1299),
        	    new Product("Mouse","HP","Stationery & Office","Electronics","Bluetooth",899),
        	    new Product("UPS","APC","Stationery & Office","Electronics","600VA",2999),
        	    new Product("Scanner","Canon","Stationery & Office","Electronics","Flatbed",5499),
        	    new Product("Projector","Epson","Stationery & Office","Electronics","1080p",25999),
        	    new Product("Webcam","Logitech","Stationery & Office","Electronics","Full HD",2999),
        	    new Product("Headset","JBL","Stationery & Office","Electronics","Noise Cancelling",1999),
        	    new Product("External Hard Drive","Seagate","Stationery & Office","Electronics","1TB",4499)
        	};
        Product[] organizers = {
        	    new Product("Desk Organizer","AmazonBasics","Stationery & Office","Organizers","Metal Mesh",599),
        	    new Product("File Folder","Solo","Stationery & Office","Organizers","A4 Size",199),
        	    new Product("Magazine Holder","Oddy","Stationery & Office","Organizers","Plastic",299),
        	    new Product("Cable Organizer","Portronics","Stationery & Office","Organizers","Silicone",149),
        	    new Product("Drawer Tray","Cello","Stationery & Office","Organizers","3 Compartment",399),
        	    new Product("Sticky Notes Set","3M Post-it","Stationery & Office","Organizers","5 Colors",149),
        	    new Product("Pen Stand","Faber-Castell","Stationery & Office","Organizers","Round",129),
        	    new Product("Calendar Stand","Oddy","Stationery & Office","Organizers","Wooden",299),
        	    new Product("File Cabinet","Godrej","Stationery & Office","Organizers","2 Drawer",5999),
        	    new Product("Whiteboard","Magneto","Stationery & Office","Organizers","Magnetic 3x2 ft",1299)
        	};
        Product[] snacks = {
        	    new Product("Lays Classic","Lays","Grocery","Snacks","Potato Chips",20),
        	    new Product("Doritos","Doritos","Grocery","Snacks","Nacho Chips",30),
        	    new Product("KurKure","KurKure","Grocery","Snacks","Masala Corn",15),
        	    new Product("Bingo Mad Angles","Bingo","Grocery","Snacks","Triangle Chips",25),
        	    new Product("Haldiram's Bhujia","Haldiram's","Grocery","Snacks","Bhujia",40),
        	    new Product("Unibic Cookies","Unibic","Grocery","Snacks","Chocolate Cookies",60),
        	    new Product("Parle-G","Parle","Grocery","Snacks","Glucose Biscuits",10),
        	    new Product("Britannia Marie","Britannia","Grocery","Snacks","Marie Biscuits",15),
        	    new Product("Pringles","Pringles","Grocery","Snacks","Potato Crisps",120),
        	    new Product("Bikano Samosa","Bikano","Grocery","Snacks","Frozen Samosa",50)
        	};
        Product[] beverages = {
        	    new Product("Coca Cola","Coca Cola","Grocery","Beverages","Soft Drink",50),
        	    new Product("Pepsi","Pepsi","Grocery","Beverages","Soft Drink",45),
        	    new Product("Sprite","Sprite","Grocery","Beverages","Soft Drink",45),
        	    new Product("Maaza","Maaza","Grocery","Beverages","Mango Drink",55),
        	    new Product("Minute Maid","Minute Maid","Grocery","Beverages","Orange Juice",70),
        	    new Product("Tropicana","Tropicana","Grocery","Beverages","Fruit Juice",80),
        	    new Product("Nescafe Coffee","Nescafe","Grocery","Beverages","Instant Coffee",150),
        	    new Product("Bru Coffee","Bru","Grocery","Beverages","Instant Coffee",140),
        	    new Product("Red Bull","Red Bull","Grocery","Beverages","Energy Drink",120),
        	    new Product("Paper Boat","Paper Boat","Grocery","Beverages","Aam Panna",60)
        	};
        Product[] spices = {
        	    new Product("Turmeric Powder","MDH","Grocery","Spices","Turmeric",60),
        	    new Product("Red Chilli Powder","Everest","Grocery","Spices","Red Chilli",80),
        	    new Product("Coriander Powder","MDH","Grocery","Spices","Coriander",70),
        	    new Product("Garam Masala","Everest","Grocery","Spices","Garam Masala",90),
        	    new Product("Cumin Seeds","MDH","Grocery","Spices","Cumin",50),
        	    new Product("Mustard Seeds","MDH","Grocery","Spices","Mustard",45),
        	    new Product("Black Pepper","Everest","Grocery","Spices","Black Pepper",120),
        	    new Product("Cloves","MDH","Grocery","Spices","Cloves",100),
        	    new Product("Cinnamon","Everest","Grocery","Spices","Cinnamon",90),
        	    new Product("Cardamom","MDH","Grocery","Spices","Cardamom",150)
        	};
        Product[] dairyProducts = {
        	    new Product("Amul Milk","Amul","Grocery","Dairy Products","Milk 1L",60),
        	    new Product("Amul Butter","Amul","Grocery","Dairy Products","Butter 100g",55),
        	    new Product("Amul Cheese","Amul","Grocery","Dairy Products","Cheese Slices",80),
        	    new Product("Mother Dairy Yogurt","Mother Dairy","Grocery","Dairy Products","Curd 500g",45),
        	    new Product("Britannia Paneer","Britannia","Grocery","Dairy Products","Paneer 200g",70),
        	    new Product("Amul Ice Cream","Amul","Grocery","Dairy Products","Ice Cream 500ml",120),
        	    new Product("Dairy Milk","Cadbury","Grocery","Dairy Products","Chocolate",40),
        	    new Product("Amul Cream","Amul","Grocery","Dairy Products","Fresh Cream 200ml",50),
        	    new Product("Mother Dairy Lassi","Mother Dairy","Grocery","Dairy Products","Lassi 500ml",55),
        	    new Product("Nestle Milkmaid","Nestle","Grocery","Dairy Products","Sweetened Condensed Milk",80)
        	};



        SubCategory[] electronics = {
            new SubCategory("Mobiles", mobiles),
            new SubCategory("Laptops", laptops),
            new SubCategory("Headphones", headphones),
            new SubCategory("PowerBanks", powerBanks)
        };

        // Add 4 more categories (Fashion, Home Decor, Stationary, Grocery)
        SubCategory[] fashion = {
            new SubCategory("Men", mensWear),
            new SubCategory("Women", womensWear),
            new SubCategory("Kids", footwear),
            new SubCategory("Accessories", watches)
        };

        SubCategory[] home = {
            new SubCategory("Furniture", furniture),
            new SubCategory("DecorItems", decorItems),
            new SubCategory("Curtain", curtains),
            new SubCategory("Lighting", lighting)
        };

        SubCategory[] grocery = {
        	    new SubCategory("Snacks", snacks),
        	    new SubCategory("Beverages", beverages),
        	    new SubCategory("Spices", spices),
        	    new SubCategory("Dairy Products", dairyProducts)
        	};


        SubCategory[] stationary = {
            new SubCategory("Pens", pens),
            new SubCategory("Notebooks", notebooks),
            new SubCategory("officeElectronics", officeElectronics),
            new SubCategory("organizers",organizers)
        };

        categories = new MainCategory[] {
            new MainCategory("Electronics", electronics),
            new MainCategory("Fashion", fashion),
            new MainCategory("Home Decor", home),
            new MainCategory("Grocery", grocery),
            new MainCategory("Stationary", stationary)
        };
    }

    static void mainMenu() {
        while (true) {
        	System.out.println(PURPLE + "\n--- MAIN MENU ---" + RESET);
        	System.out.println(BLUE + "1. Electronics" + RESET);
        	System.out.println(BLUE + "2. Fashion" + RESET);
        	System.out.println(BLUE + "3. Home Decor" + RESET);
        	System.out.println(BLUE + "4. Grocery" + RESET);
        	System.out.println(BLUE + "5. Stationary" + RESET);
        	System.out.println(YELLOW + "6. Checkout" + RESET);
        	System.out.println(RED + "7. Exit" + RESET);
            int choice = sc.nextInt();

            if (choice == 7) break;
            if (choice == 6) {
                cart.displayBill();
                payment();
            } else {
                categoryMenu(choice);
            }
        }
    }

    static void categoryMenu(int choice) {
        MainCategory cat = categories[choice - 1];
        System.out.println(PURPLE + "\n--- " + cat.name + " ---" + RESET);
        for (int i = 0; i < cat.subCategories.length; i++) {
            System.out.println((i+1) + ". " + cat.subCategories[i].name);
        }
        System.out.print("Select subcategory: ");
        int sub = sc.nextInt();
        productMenu(cat.subCategories[sub - 1]);
    }

    static void productMenu(SubCategory sub) {
        System.out.println("\n--- " + sub.name + " Products ---");
        for (int i = 0; i < sub.products.length; i++) {
            Product p = sub.products[i];
            System.out.println(GREEN + "ID              : " + (i + 1) + RESET);
            System.out.println(CYAN + "Product Name    : " + p.name + RESET);
            System.out.println(YELLOW + "Company         : " + p.company + RESET);
            System.out.println(BLUE + "Category        : " + p.category + RESET);
            System.out.println(RED + "Price           : ₹" + p.price + RESET);
            System.out.println(PURPLE + "-------------------------------------------" + RESET);
        }

        System.out.print("Select product: ");
        int prod = sc.nextInt();
        Product selected = sub.products[prod - 1];

        System.out.println(GREEN + "1. Add to Cart" + RESET);
        System.out.println(YELLOW + "2. Buy Now" + RESET);
        System.out.print("Enter choice: ");
        int action = sc.nextInt();

        if (action == 1) {
            cart.add(selected);
        } else {
            cart.add(selected);
            cart.displayBill();
            payment();
        }
    }

    static void payment() {
    	System.out.println(PURPLE + "\nChoose Payment Method:" + RESET);
    	System.out.println(YELLOW + "1. UPI" + RESET);
    	System.out.println(YELLOW + "2. Net Banking" + RESET);
        System.out.print("Enter choice: ");
        int pay = sc.nextInt();

        if (pay == 1) { // UPI
            System.out.print("Enter UPI ID: ");
            sc.next();
        } else { // Net Banking
            System.out.print("Enter Account Number: ");
            sc.next();
            System.out.print("Enter IFSC Code: ");
            sc.next();
        }

        System.out.println(GREEN + "\n✅ Payment Successful! Thank you for shopping." + RESET);

    }
}
