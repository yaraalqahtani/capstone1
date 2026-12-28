package com.example.capstone1.Service;

import com.example.capstone1.Model.Merchant;
import com.example.capstone1.Model.MerchantStock;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {
    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;
    private final ArrayList<User> userArrayList = new ArrayList<>();
    private final ArrayList<String> gifts = new ArrayList<>();

    //get
    public ArrayList<User> get() {
        return userArrayList;
    }

    //add
    public boolean add(User user1) {
        for (User user : userArrayList) {
            if (user.getUserId().equals(user1.getUserId())) {
                return false;
            }
        }
        if (user1.getSendGifts() == null) {
            user1.setSendGifts(new ArrayList<>());
        }
        if (user1.getReceivedGifts() == null) {
            user1.setReceivedGifts(new ArrayList<>());
        }
        userArrayList.add(user1);
        return true;
    }

    //update
    public boolean update(String id, User user) {
        for (int i = 0; i < userArrayList.size(); i++) {
            if (userArrayList.get(i).getUserId().equals(id)) {
                userArrayList.set(i, user);
                return true;
            }
        }
        return false;
    }

    //delete
    public boolean delete(String id) {
        for (int i = 0; i < userArrayList.size(); i++) {
            if (userArrayList.get(i).getUserId().equals(id)) {
                userArrayList.remove(i);
                return true;
            }
        }
        return false;
    }

    //this endpoint should accept user id, product id, merchant id.
    public int buyProduct(String userId, String productId, String merchantId) {
        ArrayList<Product> productArrayList = productService.get();
        ArrayList<Merchant> merchantArrayList = merchantService.get();
        ArrayList<MerchantStock> merchantStocks = merchantStockService.get();
        User foundUser = null;
        Product foundProduct = null;
        Merchant foundMerchant = null;
        MerchantStock foundStock = null;
//المسخدم اذا موجود
        for (User user : userArrayList) {
            if (user.getUserId().equals(userId)) {
                foundUser = user;
                break;
            }
        }
// المنتج اذا موجود
        for (Product product : productArrayList) {
            if (product.getProductId().equals(productId)) {
                foundProduct = product;
                break;
            }

        }
//البائع اذا موجود
        for (Merchant merchant : merchantArrayList) {
            if (merchant.getMerchantId().equals(merchantId)) {
                foundMerchant = merchant;
                break;
            }
        }
        //المنتج اذا موجود عند البائع
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getProductId().equals(productId) && merchantStock.getMerchantId().equals(merchantId)) {
                foundStock = merchantStock;
                break;
            }
        }
        if (foundUser == null) {
            return 2;
        }
        if (foundProduct == null) {
            return 3;
        }
        if (foundMerchant == null) {
            return 4;
        }
        if (foundStock == null) {
            return 5;
        }

        if (foundStock.getStock() <= 0) {
            return 6;
        }
        if (foundUser.getBalance() < foundProduct.getPrice()) {
            return 7;
        }
        //هنا ننقص السعر من حساب المستخدم
        double newValue = foundUser.getBalance() - foundProduct.getPrice();
        foundUser.setBalance(newValue);
        //ننقص من المخزون 1
        int newStock = foundStock.getStock() - 1;
        foundStock.setStock(newStock);

        return 1;
    }


    public int sendGift(String senderId, String receiverId, String productId, String merchantId, String message, boolean anonymous) {

        User sender = null;
        User receive = null;
        for (User user : userArrayList) {
            if (user.getUserId().equals(senderId)) {
                sender = user;
            }
            if (user.getUserId().equals(receiverId)) {
                receive = user;
            }

        }
        //يرجع خطا اذا مافيه مرسل
        if (sender == null) {
            return 8;
        }
        //يرجع خطا اذا مافيه مستقبل
        if (receive == null) {
            return 9;
        }
        //هنا ما ينفع المرسل هو نفسه المستقبل
        if (sender.getUserId().equals(receiverId)) {
            return 10;
        }
        //اعادة استخدام للاند بوينت حقت الشراء لتقليل التكرار

        int result = buyProduct(senderId, productId, merchantId);

        if (result != 1) {
            return result;//يرجع لي رقم الخطا
        }
        // تم الشراء
        String giftId = "Gift" + (gifts.size() + 1);// هنا كل هدية تتسجل لها اي دي خاص مرتبط بالعدد الموجود
        sender.getSendGifts().add(giftId);//نضيف الهدية في قائمة هدايا المرسل
        receive.getReceivedGifts().add(giftId);//نفس الفكرة بس من ناحية المستقبل ونفس اي دي لانها نفس الهدية

        String giftDetails = giftId + "," + senderId + "," + receiverId + "," + productId + ","//هنا حفظت تفاصيل الهدية بمتغير واحد
                + merchantId + "," + message + "," + anonymous + ",sent";
        gifts.add(giftDetails);//ضفت التفاصيل للقائمة اللي فوق اسمها قيفت
        return 1;// نجاح التحقق
    }

    //viewGift
    public String viewGift(String giftId) {
        for (String gift : gifts) {
            String[] details = gift.split(",");
            if (details[0].equals(giftId)) {
                return gift;

            }
        }
        return null;

    }
    //getAllGifts
    public ArrayList<String>getAllGifts(){
        return gifts;
    }

    //updateGiftMessage
    public int updateGiftMessage(String giftId, String senderId, String newMessage) {
        for (String gift : gifts) {
            String[] details = gift.split(",");
            if (details[0].equals(giftId)) {

                if (!details[1].equals(senderId)) {
                    return 3;
                }
                if (!details[7].equals("sent")) {
                    return 4;
                }

                details[5] = newMessage;
                gifts.set(gifts.indexOf(gift), String.join(",", details));
                return 1;
            }
        }
        return 2;
    }

    //
    public int cancelGift(String giftId,String senderId){
        for (int i=0;i<gifts.size();i++){
            String gift=gifts.get(i);
            String[]details=gift.split(",");
            if (details[0].equals(giftId)){
                if (!details[1].equals(senderId)){
                    return 3;
                }
                if(!details[7].equals("sent")){
                    return 4;
                }
                //
                User sender=null;
                for (User user:userArrayList){
                    if (user.getUserId().equals(senderId)){
                        sender=user;
                        break;
                    }
                }
                Product product=null;
                for (Product pro:productService.get()){
                   if(pro.getProductId().equals(details[3])){
                       product=pro;
                       break;
                   }
                }
                MerchantStock merchantStock=null;
                for (MerchantStock stock : merchantStockService.get()){
                    if (stock.getProductId().equals(details[3])&&stock.getMerchantId().equals(details[4])){
                        merchantStock=stock;
                        break;
                    }
                }
                if (sender==null||product==null||merchantStock==null){
                    return 5;
                }
                //++ بعد نجاح التحقق ++

                //رجعنا الفلوس لحساب العميل
                 sender.setBalance(sender.getBalance()+product.getPrice());
                //رجعنا المنتج للمخزون
                 merchantStock.setStock(merchantStock.getStock()+1);
                 //غيرنا الحالة الى تم الالغاء
                 details[7]="Canceled";
                 gifts.set(i,String.join(",",details));

                return 1;
            }

        }
        return 2;
    }
    //reSend canceled gift
    public int resendGift(String giftId,String senderId){
        for (int i=0;i<gifts.size();i++){

            String gift=gifts.get(i);
            String [] details=gift.split(",");

            if(details[0].equals(giftId)){
                if (!details[1].equals(senderId)){
                    return 3;
                }
                if(!details[7].equals("Canceled")){
                    return 4;
                }
                User sender=null;
                for (User user:userArrayList){
                    if (user.getUserId().equals(senderId)){
                        sender=user;
                        break;
                    }
                }

                Product product=null;
                for (Product prod: productService.get()){
                    if (prod.getProductId().equals(details[3])){
                        product=prod;
                        break;
                    }
                }
                MerchantStock merchantStock=null;
                for (MerchantStock mer: merchantStockService.get()){
                    if (mer.getMerchantId().equals(details[4])&&mer.getProductId().equals(details[3])){
                        merchantStock=mer;
                        break;
                    }
                }
                if (merchantStock==null||product==null||sender==null){
                    return 5;
                }
                if (sender.getBalance()<product.getPrice()){
                    return 6;
                }
                if (merchantStock.getStock()<=0){
                    return 7;
                }

                double newBalance=sender.getBalance()-product.getPrice();
                sender.setBalance(newBalance);
                merchantStock.setStock(merchantStock.getStock()-1);
                details[7]="sent";
                gifts.set(i,String.join(",",details));
                return 1;

            }

        }
        return 2;
    }
public int giftReceived(String giftId,String receivedId){
        for (int i=0;i<gifts.size();i++){
            String gift=gifts.get(i);
            String[]details =gift.split(",");
            if (details[0].equals(giftId)){
                if (!details[2].equals(receivedId)){
                    return 3;
                }
                if(!details[7].equals("sent")){
                    return 4;
                }
               details[7]="Received";
                gifts.set(i,String.join(",",details));
                return 1;
            }

        }
        return 2;

}












}









