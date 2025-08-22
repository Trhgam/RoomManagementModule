
package util;

public class Inputter implements Acceptable{

    
    public static int  inputInt(String inputMsg, String errMsg){
        while(true){
            try{
                System.out.printf(inputMsg);
                int value = Integer.parseInt(sc.nextLine());
                return value;
            }catch(NumberFormatException e){
                System.out.println(errMsg);
            }
        }
    }
     public static int  inputInt(String inputMsg, String errMsg,
            int lowerBound, int upperBound){
        while(true){
            try{
                System.out.printf(inputMsg);
                int value = Integer.parseInt(sc.nextLine());
                if(value < lowerBound || value > upperBound){
                    throw new Exception();
                }
                return value;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }

    public static String inputString(String inputMsg, String errMsg){
        while(true){
            try{
                System.out.printf(inputMsg);
                String str = sc.nextLine();
                if(str.isEmpty()){
                    throw new Exception();
                }
                return str;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
     public static String inputStringToAcceptNull(String inputMsg){
        while (true) {
            System.out.printf(inputMsg);
            String str = sc.nextLine();
            if (str.isEmpty()) {
                str = "";
            }
            if (str.length() > -1) {
                return str;
            }
        }
    }
     //nhập vào chuỗi kèm câu mời , câu chửi , câu regex
    public static String inputString(String inputMsg, String errMsg,
            String regex){
        while(true){
            try{
                System.out.printf(inputMsg);
                String str = sc.nextLine();
                if(str.isEmpty() || !str.matches(regex) ){
                    throw new Exception();
                }
                return str;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
   
    //hàm nhận vào 1 câu mời, câu chởi ,regex , giới hạn kí tự của chuỗi 
    public static String inputString(String inputMsg, String errMsg,
                 String regex,int lowerLength, int UpperLength){
        while(true){
            try{
                System.out.printf(inputMsg);
                String str = sc.nextLine();
                if(str.isEmpty() || !str.matches(regex)|| str.length() < lowerLength || str.length() > UpperLength){
                    throw new Exception();
                }
                return str;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
     // hàm nhận vào 1 double number 
    public static double inputDoubleString (String inputMsg, String errMsg){
        while(true){
            try{
                System.out.printf(inputMsg);
                double value = Double.parseDouble(sc.nextLine());
                return value;
            }catch(NumberFormatException e){
                System.out.println(errMsg);
            }
        }
    }
    //hàm nhận vào 1 double và điều kiện 
     public static double inputDoubleString (String inputMsg, String errMsg,
                                    double  lowerBound , double upperBound){
        while(true){
            try{
                System.out.printf(inputMsg);
                double value = Double.parseDouble(sc.nextLine());
                if(value < lowerBound || value > upperBound){
                    throw new Exception();
                }
                return value;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
    
    public static String inputPhoneNumberAcceptNull(String inputMsg, String errMsg) {
        String phone = "";
        while (true) {
            System.out.println(inputMsg);
            phone = sc.nextLine().trim();
            if (phone.matches(VIETTEL_VALID_PHONE) || phone.matches(MOBI_VALID_PHONE)
                    || phone.matches(VINA_VALID_PHONE)|| phone.equals("")) {
                break;

            } else {
                System.out.println(errMsg);
            }
        }
        return phone;
    }

        public static String inputPhoneNumber(String inputMsg, String errMsg) {
        String phone = "";
        while (true) {
            System.out.println(inputMsg);
            phone = sc.nextLine().trim();
            if (phone.matches(VIETTEL_VALID_PHONE) || phone.matches(MOBI_VALID_PHONE)
                    || phone.matches(VINA_VALID_PHONE)) {
                break;

            } else {
                System.out.println(errMsg);
            }
        }
        return phone;
    }

    public static String formatEachWord(String input) {
        if (input == null || input.trim().isEmpty()) {
            return input;
        }

        String[] words = input.trim().toLowerCase().split("\\s+");  // Tách theo khoảng trắng
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return result.toString().trim();
    }
}
