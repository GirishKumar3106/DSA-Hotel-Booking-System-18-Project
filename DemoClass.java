package dsaProject2;
import java.io.FileWriter;
import java.util.*;


import java.io.*;

public class DemoClass {
	static Scanner sc= new Scanner(System.in);
	static int recordcount=200;
    static int id=1000;
    static int count=0;
    static DataUsingArray oi[]= new DataUsingArray[200];
    
   static Queue queue = new Queue(5);
   static PriorityQueue pqueue= new PriorityQueue(5);
   static Stack undoStack = new Stack(10);
   static HashTable hashTable = new HashTable(20);
    
   static records records = new records(); 
    
    
    
	public static void main(String[] args)
	{
		load();
		loadFromFile(records);
		
		
	 boolean flag = true;
     while (flag) { 
         System.out.println("----✌️Welcome to KL Hotel Booking:😊----");
         System.out.println("1. Add Record 😌");
         System.out.println("2. Display all records");
         System.out.println("3. Add new room details (for hotel owner)");
         System.out.println("4. Search for a record of customer");
         System.out.println("5. Sort all records");
         System.out.println("6. Undo Recently added record");
         System.out.println("7. Do priority order first");
         System.out.println("8. Show all rooms");
         System.out.println("9. ❌ Exit");
         System.out.println();
         System.out.print("Enter Choice:");
         
         int ch = sc.nextInt();
         sc.nextLine();
         switch(ch) {
         case 1: 
        	    System.out.print("Enter ID: ");
        	    int id = sc.nextInt();
        	    sc.nextLine();
        	    System.out.print("Enter Name: ");
        	    String name = sc.nextLine();
        	    System.out.print("Enter Room No: ");
        	    int room = sc.nextInt();
        	    sc.nextLine();
        	    boolean roomiss=false;
        	    for(int i=0;i<count;i++)
        	    {
        	    	if(oi[i].roomnumb== room)
        	    	{
        	    		roomiss=true;
        	    		break;
        	    	}
        	    }
        	    if(roomiss)
        	    {
        	    System.out.print("Enter Check-in (dd-MM-yyyy): ");
        	    String ci = sc.nextLine();
        	    System.out.print("Enter Check-out (dd-MM-yyyy): ");
        	    String co = sc.nextLine();
        	    System.out.print("Enter Payment: ");
        	    double pay = sc.nextDouble();
        	    sc.nextLine();
        	    System.out.print("Is urgent? (true/false): ");
        	    boolean urg = sc.nextBoolean();

        	    Record r = new Record(id, name, room, ci, co, pay, urg);
        	    records.addRecord(r);  

        	    queue.enqueue(r);
        	    if (urg) {
        	        pqueue.insert(r);
        	    }
        	    undoStack.push(r);
        	    System.out.println("Record added.");
        	    }
        	    else {
        	    	System.out.println("Room not there in this hotel");
        	    }
        	    break;

        	 
        	 
         case 2:
        	 records.display();
        	 break;
        	 
         case 3:
        	 add();
        	 break;
        	 
         case 4:
        	 System.out.println("Search by: 1.ID 2.Name");
             int s = sc.nextInt();
             sc.nextLine();
             Record[] arrSearch = records.toArray();
             if (s == 1) {
                 System.out.print("Enter ID to search: ");
                 int sid = sc.nextInt();
                 sc.nextLine();
                 bubbleSort(arrSearch);
                 int left = 0, right = arrSearch.length - 1;
                 boolean found = false;
                 while (left <= right) {
                     int mid = (left + right) / 2;
                     if (arrSearch[mid].customerID == sid) {
                         System.out.println("Found: " + arrSearch[mid].name);
                         found = true;
                         break;
                     } else if (arrSearch[mid].customerID < sid) left = mid + 1;
                     else right = mid - 1;
                 }
                 if (!found) {System.out.println("Not found!");}
                 
             } else if (s == 2) {
                 System.out.print("Enter Name to search: ");
                 String sname = sc.nextLine();
                 boolean found = false;
                 for (Record rec : arrSearch) {
                     if (rec.name.equalsIgnoreCase(sname)) {
                         System.out.println("Found ID: " + rec.customerID +"Name: "+rec.name+ "Check-in: "+rec.checkIn + "Check- out:  "+rec.checkOut+ " Payment: "+rec.roomNo);
                         found = true;
                         
                     }
                 }
                 if (!found) System.out.println("Not found!");
             }
             break;
             
             
         case 5: 
        	 System.out.println("Sort by: 1.Bubble 2.Insertion 3.Quick");
             int sortChoice = sc.nextInt();
             sc.nextLine();
             Record[] arrSort = records.toArray();
             if (sortChoice == 1) bubbleSort(arrSort);
             else if (sortChoice == 2) insertionSort(arrSort);
             else if (sortChoice == 3) quickSort(arrSort, 0, arrSort.length - 1);
             records.tolinkedlistagain(arrSort);
             System.out.println("Records sorted.");
             break;
             
         case 6:
        	 Record undo = undoStack.pop();
             if (undo != null) 
            	 {
            	 System.out.println("Undo: removed " + undo.name);
            	 }
             break;
             
         case 7:
             Record urgent = pqueue.remove();
             if (urgent != null) System.out.println("Processed urgent: " + urgent.name);
             break;
             
         case 8:
        	    System.out.println("---- All Rooms ----");
        	    if (count == 0) {
        	        System.out.println("No rooms available.");
        	    } else {
        	        for (int i = 0; i < count; i++) {
        	            if (oi[i] != null) {
        	                System.out.println(
        	                    "Room No: " + oi[i].roomnumb +
        	                    "\tRating: " + oi[i].rating +
        	                    "\tPrice: " + oi[i].price +
        	                    "\tIssued: " + oi[i].issued
        	                );
        	            }
        	        }
        	    }
        	    break;

        	 
         case 9:
        	 flag = false;
        	 System.out.println("Exiting the program...");
        	 save();
        	 saveToFile(records);
        	 break;
        	 
        	 default:
        		 System.out.println("Invalid choice");
         }
         
     }
     

     
	}
	
	
	

	
	public static void add()
 	{
		System.out.print("Enter management id: ");
		String id=sc.next();
		System.out.print("Enter password: ");
		String psd=sc.next();
		if(id.equals("klhadmin") && psd.equals("123456"))

		{
			int ch;
			do {
				
			
 		System.out.print("Enter the room number: ");
 		int number= sc.nextInt();
 		sc.nextLine();
 		System.out.print("Enter rating of the room ");
 		String rating=sc.next();
 		System.out.print("Enter cost of the room ");
 		String price=sc.next();
 		System.out.println("Enter whether room issued or not");
 		boolean issued=sc.nextBoolean();
 
 		
 	    
 	    
 	    oi[count++]= new DataUsingArray(number,rating,price,issued);
 	    hashTable.insert(number);
 	    
 	    
 	    System.out.println("Record added successfully....");
 	    System.out.print("Do you want to add one more room? press 1 to add: ");
 	    ch=sc.nextInt();
 	    sc.nextLine();
			}while(ch==1);
		}
		else {
			System.out.println("Wrong password");
		}
 	    
 	  
 	}
	
	

	
	public static void save()
	{
		try(FileWriter fw= new FileWriter("record.txt"))		
		{
		for(int i=0;i<oi.length;i++)
		{   
			if(!(oi[i]==null))
				fw.write(oi[i].roomnumb+","+oi[i].rating+","+oi[i].price+","+oi[i].issued+ "\n");

		}
		}
		
		catch(Exception e)
		{
			System.out.println("File not found");
			e.printStackTrace();
		}
		
		
	
	}
	
	public static void load()
	{
		
		try(FileReader fw= new FileReader("record.txt");
				Scanner file= new Scanner(fw))
		{
			while(file.hasNextLine())
			{
				String parts[]= file.nextLine().split(",");
			    DataUsingArray b= new DataUsingArray(Integer.parseInt(parts[0]), parts[1], parts[2], Boolean.parseBoolean(parts[3]));
			    oi[count++]=b;
			    	
			}
		}
		catch(Exception e)
		{
			System.out.println("File Not Found");
		}
	}
	
	static void saveToFile(records list) {
	    try(BufferedWriter bw = new BufferedWriter(new FileWriter("records1.txt"))) {
	        Record temp = list.head;
	        while(temp != null) {
	            bw.write(temp.customerID + "," + temp.name + "," + temp.roomNo + "," +
	                     temp.checkIn + "," + temp.checkOut + "," + temp.payment + "," + temp.urgent);
	            bw.newLine();
	            temp = temp.link;
	        }
	        System.out.println("Data saved to file.");
	    } catch(IOException e) {
	        System.out.println("Error saving file: " + e.getMessage());
	    }
	}

	  

	static void loadFromFile(records list) {
	    try(BufferedReader br = new BufferedReader(new FileReader("records1.txt"))) {
	        String line;
	        while((line = br.readLine()) != null) {
	            String[] parts = line.split(",");
	            Record r = new Record(
	                Integer.parseInt(parts[0]), parts[1], Integer.parseInt(parts[2]),
	                parts[3], parts[4], Double.parseDouble(parts[5]), Boolean.parseBoolean(parts[6])
	            );
	            list.addRecord(r);
	        }
	        System.out.println("Data loaded from file.");
	    } catch(IOException e) {
	        System.out.println("No existing file found.");
	    }
	}


	

	
	static void bubbleSort(Record[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].customerID > arr[j + 1].customerID) {
                    Record temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    static void insertionSort(Record[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Record key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].customerID > key.customerID) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static void quickSort(Record[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(Record[] arr, int low, int high) {
        Record pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].customerID < pivot.customerID) {
                i++;
                Record temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Record temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}



    class Record {
        int customerID;
        String name;
        int roomNo;
        String checkIn;
        String checkOut;
        double payment;
        boolean urgent;
        Record link; 

        Record(int id, String n, int room, String in, String out, double pay, boolean urg) {
            customerID = id;
            name = n;
            roomNo = room;
            checkIn = in;
            checkOut = out;
            payment = pay;
            urgent = urg;
            link = null;
        }
    }
    
    
    class records {
        Record head;

        void addRecord(Record r) {
            if (head == null) {
                head = r;
            } else {
                Record temp = head;
                while (temp.link != null) {
                    temp = temp.link;
                }
                temp.link = r;
            }
        }
        
        void display() {
            Record temp = head;
            if (temp == null) {
                System.out.println("No records.");
                return;
            }
           
            while (temp != null) {
                System.out.println("ID: "+temp.customerID + "\t"+"Customer NAme: " + temp.name + "\t"+"Room Number Chosen: " + temp.roomNo + "\t"+"Check-In date: "+ temp.checkIn + "\t"+"Check-out Date: " + temp.checkOut + "\t"+"Payment Amount: " + temp.payment + "\t"+"Urgency: " + temp.urgent);
                temp = temp.link;
            }
        }
        
        Record[] toArray() {
            int size = 0;
            Record temp = head;
            while (temp != null) {
                size++;
                temp = temp.link;
            }
            Record[] arr = new Record[size];
            temp = head;
            for (int i = 0; i < size; i++) {
                arr[i] = temp;
                temp = temp.link;
            }
            return arr;
        }
        
        public void tolinkedlistagain(Record Array[])
        {
        	head=null;
        	
        	for(int i=0;i<Array.length;i++)
        	{
        		Record r=Array[i];
        		r.link=null;
        		addRecord(r);
        		
        	}
        }
    }


