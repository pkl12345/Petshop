package com.example.demo2;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.PrintWriter;




import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Date;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    @FXML
    private TableView<CustomerDataBase> Purchase_tableView;
    @FXML
    private TableView<petDataBase> addPets_tableview;
    @FXML
    private Button addPets_add;
    @FXML
    private Button addPets_clear;
    @FXML
    private Button addPets_delete;
    @FXML
    private TextField addPets_search;
    @FXML
    private Button addPets_update;

    @FXML
    private TableColumn<petDataBase, String> addPets_coi_price;
    @FXML
    private TableColumn<petDataBase, String> addPets_coi_age;
    @FXML
    private TableColumn<petDataBase, String> addPets_coi_breed;
    @FXML
    private TableColumn<petDataBase, String> addPets_coi_petid;
    @FXML
    private TableColumn<petDataBase, String> addPets_coi_sex;
    @FXML

    private AnchorPane addPets_form;
    @FXML
    private TextField addPets_petid;
    @FXML
    private TextField addPets_age;
    @FXML
    private TextField addPets_breed;
    @FXML
    private TextField addPets_price;
    @FXML
    private ComboBox<?> addPets_sex;
    @FXML
    private Button addpets_btn;
    @FXML
    private Button close;
    @FXML
    private Button logout;
    @FXML
    private Button minimlze;

    @FXML
    private Label home_availablepets;
    @FXML
    private Button home_btn;
    @FXML
    private Label home_totalcustomers;
    @FXML
    private Label home_totalincome;

    @FXML
    private Button purchase_add;
    @FXML
    private TextField purchase_amount;
    @FXML
    private Label purchase_balance;
    @FXML
    private ComboBox<?> purchase_breed;
    @FXML
    private Button purchase_btn;
    @FXML
    private TableColumn<CustomerDataBase, String> purchase_coi_age;
    @FXML
    private TableColumn<CustomerDataBase, String> purchase_coi_breed;
    @FXML
    private TableColumn<CustomerDataBase, String> purchase_coi_petid;
    @FXML
    private TableColumn<CustomerDataBase, String> purchase_coi_price;
    @FXML
    private TableColumn<CustomerDataBase, String> purchase_coi_quantify;
    @FXML
    private TableColumn<CustomerDataBase, String> purchase_coi_sex;
    @FXML
    private AnchorPane purchase_form;
    @FXML
    private Button purchase_pay;
    @FXML
    private ComboBox<?> purchase_petid;
    @FXML
    private Spinner<Integer> purchase_quantify;
    @FXML
    private Label purchase_total;
    @FXML
    private Label username;
    @FXML
    private AnchorPane main_form;
    @FXML
    private AnchorPane home_form;

    private double x = 0;
    private double y = 0;
    private Connection connect;
    private PreparedStatement prepare;
    private Statement statement;
    private ResultSet result;
    private ObservableList<petDataBase> addPetsList;
    private String [] sexList = {"Male","Female"};
    private SpinnerValueFactory<Integer>spinner;
    private int qty;
    private int customerid;
    private ObservableList<CustomerDataBase>purchaseList;
    private double totalP = 0;
    private double totalDisplay;
    private double amount;
    private double balance;


    public void homeDisplayAP(){
        String sql = "SELECT COUNT(id) From petshop.pet";
        connect = DataBase.connectDB();
        int countAP = 0;
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()){
                countAP = result.getInt("COUNT(id)");
            }

            home_availablepets.setText(String.valueOf(countAP));

        }catch(Exception e){e.printStackTrace();}
    }

    public void homeDisplayTI(){
        String sql = "SELECT SUM(total) FROM petshop.customer_info";

        connect = DataBase.connectDB();
        double sumTI = 0;
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()){
                sumTI = result.getDouble("SUM(total)");
            }
            home_totalincome.setText("$" + String.valueOf(sumTI));

        }catch(Exception e){e.printStackTrace();}
    }
    public void homeDisplayTC(){
        String sql = "SELECT COUNT(id) FROM petshop.customer_info";
        connect = DataBase.connectDB();
        int countTC =0;
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()){
                countTC = result.getInt("COUNT(id)");
            }

            home_totalcustomers.setText(String.valueOf(countTC));


        }catch(Exception e){e.printStackTrace();}
    }

    public void addPetsSexList(){
        List<String> listS = new ArrayList<>();
        for (String data: sexList){
            listS.add(data);
        }
        ObservableList listD = FXCollections.observableArrayList(listS);
        addPets_sex.setItems(listD);
    }

    public void addPetsAdd(){
        String sql = "INSERT INTO pet (pet_id, breed, sex, age,price, date) VALUES (?, ?, ? , ?, ?, ?)";
        connect = DataBase.connectDB();

        try{
            Alert alert;

            if( addPets_petid.getText().isEmpty()
                    || addPets_breed.getText().isEmpty()
                    || addPets_sex.getSelectionModel().getSelectedItem() == null
                    || addPets_age.getText().isEmpty()
                    || addPets_price.getText().isEmpty()){
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all black fields");
                alert.showAndWait();
            }else {

                String checkData = "SELECT pet_id FROM pet WHERE pet_id = '"+addPets_petid.getText()+"' ";
                statement = connect.createStatement();
                result = statement.executeQuery(checkData);

                if(result.next()){
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Pet ID: "+ addPets_petid.getText() + "was already exist!");
                    alert.showAndWait();

                }else {
                    prepare = connect.prepareStatement(sql);
                    prepare.setString(1, addPets_petid.getText());
                    prepare.setString(2, addPets_breed.getText());
                    prepare.setString(3, (String) addPets_sex.getSelectionModel().getSelectedItem());
                    prepare.setString(4, addPets_age.getText());
                    prepare.setString(5,addPets_price.getText());


                    Date date = new Date();
                    java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                    prepare.setString(6, String.valueOf(sqlDate));

                    prepare.executeUpdate();

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Added!");
                    alert.showAndWait();

                    addPetsShowListData ();
                    addPestClear();
                }
            }
            addPetsShowListData ();
            addPestClear();

        }catch(Exception e){e.printStackTrace();}

    }

    public void addPestClear(){

        addPets_petid.setText("");
        addPets_breed.setText("");
        addPets_sex.getSelectionModel().clearSelection();
        addPets_age.setText("");
        addPets_price.setText("");
    }

    public void addPetsUpdate(){
        String sql = "UPDATE petshop.pet SET breed = '"
                + addPets_breed.getText() + "', sex = '"
                + addPets_sex.getSelectionModel().getSelectedItem() + "', age = '"
                + addPets_age.getText()+"', price = '"
                + addPets_price.getText() +"' WHERE pet_id = '"
                + addPets_petid.getText()+ "'";

        connect = DataBase.connectDB();

        try{

            Alert alert;

            if( addPets_petid.getText().isEmpty()
                    || addPets_breed.getText().isEmpty()
                    || addPets_sex.getSelectionModel().getSelectedItem() == null
                    || addPets_age.getText().isEmpty()
                    || addPets_price.getText().isEmpty()) {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all black fields");
                alert.showAndWait();
            }else{
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to UPDATE Pet ID: " + addPets_petid.getText() + "?");
                Optional<ButtonType> optional = alert.showAndWait();

                if(optional.get().equals(ButtonType.OK)){
                    statement = connect.createStatement();
                    statement.executeUpdate(sql);

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Update!");
                    alert.showAndWait();

                    addPetsShowListData ();
                    addPestClear();
                }

            }
            addPetsShowListData ();
            addPestClear();


        }catch(Exception e){e.printStackTrace();}
    }

    public void addPetsDelete(){

        String sql ="DELETE FROM petshop.pet WHERE pet_id = '" + addPets_petid.getText() + "'";

        connect = DataBase.connectDB();

        try{
            Alert alert;

            if( addPets_petid.getText().isEmpty()
                    || addPets_breed.getText().isEmpty()
                    || addPets_sex.getSelectionModel().getSelectedItem() == null
                    || addPets_age.getText().isEmpty()
                    || addPets_price.getText().isEmpty()) {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all black fields");
                alert.showAndWait();
            }else{
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to DELETE Pet ID: " + addPets_petid.getText() + "?");
                Optional<ButtonType> optional = alert.showAndWait();

                if(optional.get().equals(ButtonType.OK)){
                    statement = connect.createStatement();
                    statement.executeUpdate(sql);

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Deleted!");
                    alert.showAndWait();

                    addPetsShowListData ();
                    addPestClear();
                }

            }
            addPetsShowListData ();
            addPestClear();



        }catch(Exception e){e.printStackTrace();}
    }

    public ObservableList<petDataBase> addPetsListData() {
        ObservableList<petDataBase> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM petshop.pet";

        connect = DataBase.connectDB();

        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            petDataBase petD;

            while (result.next()) {
                petD = new petDataBase(result.getString("pet_id")
                        , result.getString("breed")
                        , result.getString("sex")
                        , result.getInt("age")
                        , result.getDouble("price"));

                listData.add(petD);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return listData;
    }
    public void searchPets() {
        String keyword = addPets_search.getText().toLowerCase();

        if (!keyword.isEmpty()) {
            FilteredList<petDataBase> filteredList = addPetsList.filtered(pet ->
                    String.valueOf(pet.getPetId()).contains(keyword) ||
                            pet.getBreed().toLowerCase().contains(keyword) ||
                            pet.getSex().toLowerCase().contains(keyword) ||
                            String.valueOf(pet.getAge()).contains(keyword) ||
                            String.valueOf(pet.getPrice()).contains(keyword));

            addPets_tableview.setItems(filteredList);
        } else {
            // Nếu ô tìm kiếm trống, hiển thị toàn bộ danh sách
            addPets_tableview.setItems(addPetsList);
        }

        // Lưu từ khóa tìm kiếm vào file text
        saveSearchKeyword(keyword);
    }

    private void saveSearchKeyword(String keyword) {
        try (FileWriter fileWriter = new FileWriter("search_history.txt", true);
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
             PrintWriter printWriter = new PrintWriter(bufferedWriter)) {

            printWriter.println(keyword);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void addPetsShowListData () {
        addPetsList = addPetsListData();

        addPets_coi_petid.setCellValueFactory(new PropertyValueFactory<>("petId"));
        addPets_coi_breed.setCellValueFactory(new PropertyValueFactory<>("breed"));
        addPets_coi_sex.setCellValueFactory(new PropertyValueFactory<>("sex"));
        addPets_coi_age.setCellValueFactory(new PropertyValueFactory<>("age"));
        addPets_coi_price.setCellValueFactory(new PropertyValueFactory<>("price"));

        addPets_tableview.setItems(addPetsList);


    }

    public void addPetsSelect(){
        petDataBase petD = addPets_tableview.getSelectionModel().getSelectedItem();
        int num = addPets_tableview.getSelectionModel().getSelectedIndex();

        if((num - 1) < -1) {
            return;}

        addPets_petid.setText(String.valueOf(petD.getPetId()));
        addPets_breed.setText(petD.getBreed());
        addPets_age.setText(String.valueOf(petD.getAge()));
        addPets_price.setText(String.valueOf(petD.getPrice()));

    }

    public void switchForm(ActionEvent event){
        if(event.getSource() == home_btn){
            home_form.setVisible(true);
            addPets_form.setVisible(false);
            purchase_form.setVisible(false);

            homeDisplayAP();
            homeDisplayTI();
            homeDisplayTC();

        }else if(event.getSource() == addpets_btn){
            home_form.setVisible(false);
            addPets_form.setVisible(true);
            purchase_form.setVisible(false);

            addPetsShowListData();
            addPetsSexList();


        }else if(event.getSource() == purchase_btn){
            home_form.setVisible(false);
            addPets_form.setVisible(false);
            purchase_form.setVisible(true);

            purchase_petid();
            purchaseBeerd();
            purchaseSpinner();
            purchaseShowListData();
            purchaseDisplayTotal();

        }
    }

    public void purchase_petid(){
        String sql = "SELECT * FROM petshop.pet";

        connect = DataBase.connectDB();

        try{
            ObservableList listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while(result.next()){
                listData.add(result.getString("pet_id"));
            }
            purchase_petid.setItems(listData);
            purchaseBeerd();

        }catch(Exception e){e.printStackTrace();}
    }

    public void purchaseAdd(){
        purchaseCustomeid();
        String sql = "INSERT INTO customer (customer_id, pet_id, breed, sex, age, quantify, price, date)"+ "VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        connect = DataBase.connectDB();

        try{

            Alert alert;

            if(purchase_petid.getSelectionModel().getSelectedItem() == null
                    || purchase_breed.getSelectionModel().getSelectedItem() == null
                    || qty == 0){

                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Invalid :3");
                alert.showAndWait();

            }else {

                String sexInfo = "";
                String ageInfo = "";
                double price = 0;

                String checkData = "SELECT * FROM petshop.pet WHERE pet_id = '" + purchase_petid.getSelectionModel().getSelectedItem() + "'";
                statement = connect.createStatement();
                result = statement.executeQuery(checkData);

                if (result.next()) {
                    sexInfo = result.getString("sex");
                    ageInfo = result.getString("age");
                    price = result.getDouble("price");

                }
                prepare = connect.prepareStatement(sql);
                prepare.setString(1, String.valueOf(customerid));
                prepare.setString(2, (String) purchase_petid.getSelectionModel().getSelectedItem());
                prepare.setString(3, (String) purchase_breed.getSelectionModel().getSelectedItem());
                prepare.setString(4, sexInfo);
                prepare.setString(5, ageInfo);
                prepare.setString(6, String.valueOf(qty));


                totalP = (price * qty);
                prepare.setString(7, String.valueOf(totalP));
                Date date = new Date();
                java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                prepare.setString(8, String.valueOf(sqlDate));

                prepare.executeUpdate();

                purchaseShowListData();
                purchaseDisplayTotal();
            }


        }catch(Exception e){e.printStackTrace();}
        purchaseShowListData();
    }

    public void purchaseBeerd(){
        String sql = "SELECT * FROM petshop.pet WHERE pet_id = '"+purchase_petid.getSelectionModel().getSelectedItem()+"'";

        connect = DataBase.connectDB();

        try{
            ObservableList listData = FXCollections.observableArrayList();

            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()){
                listData.add(result.getString("breed"));
            }
            purchase_breed.setItems(listData);

        }catch(Exception e){e.printStackTrace();}
    }

    public void purchaseSpinner(){
        spinner = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0);
        purchase_quantify.setValueFactory(spinner);
    }
    public void purchaseQty(){
        qty = purchase_quantify.getValue();
    }

    public void purchaseCustomeid() {
        String sql = "SELECT customer_id FROM petshop.customer";
        connect = DataBase.connectDB();
        int checkid = 0;

        try {

            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()){
                customerid = result.getInt("customer_id");
            }

            String checkData = "SELECT * FROM petshop.customer_info";
            statement= connect.createStatement();
            result = statement.executeQuery(checkData);

            while (result.next()){
                checkid = result.getInt("customer_id");
            }
            if(customerid == 0){
                customerid +=1;
            }else if(customerid == checkid){
                customerid +=1;
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void purchaseDisplayTotal(){
        purchaseCustomeid();
        String sql = "SELECT SUM(price) FROM petshop.customer WHERE customer_id = '" + customerid+"'";

        connect = DataBase.connectDB();

        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            if(result.next()){
                totalDisplay = result.getDouble("SUM(price)");
            }
        }catch(Exception e){e.printStackTrace();}

        purchase_total.setText("$"+totalDisplay);

    }

    public void purchaseAmount(){
        Alert alert;

        if (totalDisplay == 0 || purchase_amount.getText().isEmpty()) {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Invalid input");
            alert.showAndWait();
        }else{
            amount = Double.parseDouble((purchase_amount.getText()));
            if(amount < totalDisplay){
                purchase_amount.setText("");
                balance = 0;
            }else{
                balance = (amount - totalDisplay);
            }
        }
        purchase_balance.setText("$" + String.valueOf(balance));
    }
    public void purchasePay() {
        String sql = "INSERT INTO petshop.customer_info(customer_id, total, date)" + "VALUES(?,?,?)";

        connect = DataBase.connectDB();

        try {
            Alert alert;
            if( purchase_amount.getText().isEmpty()){
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please choose product First");
                alert.showAndWait();
            }else {

                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure ?");
                Optional<ButtonType> option = alert.showAndWait();


                if(option.get().equals(ButtonType.OK)){
                    prepare = connect.prepareStatement(sql);
                    prepare.setString(1, String.valueOf(customerid));
                    prepare.setString(2, String.valueOf(totalDisplay));

                    Date date = new Date();
                    java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                    prepare.setString(3, String.valueOf(sqlDate));
                    prepare.executeUpdate();

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfull!");
                    alert.showAndWait();

                    purchase_amount.setText("");
                    purchase_balance.setText("$0.0");

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public ObservableList<CustomerDataBase>purchaseListData(){
        purchaseCustomeid();
        ObservableList<CustomerDataBase>listData = FXCollections.observableArrayList();
        String sql ="SELECT * FROM petshop.customer WHERE customer_id = '"+ customerid+"'";
        connect = DataBase.connectDB();
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            CustomerDataBase customerD;

            while(result.next()){
                customerD = new CustomerDataBase(result.getInt("customer_id")
                        , result.getInt("pet_id")
                        , result.getString("breed")
                        , result.getString("sex")
                        ,result.getInt("age")
                        , result.getInt("quantify")
                        , result.getDouble("price")
                        , result.getDate("date"));
                listData.add(customerD);
            }

        }catch(Exception e){e.printStackTrace();}
        return listData;
    }

    public void purchaseShowListData(){
        purchaseList = purchaseListData();
        purchase_coi_petid.setCellValueFactory(new PropertyValueFactory<>("petid"));
        purchase_coi_breed.setCellValueFactory(new PropertyValueFactory<>("breed"));
        purchase_coi_sex.setCellValueFactory(new PropertyValueFactory<>("sex"));
        purchase_coi_age.setCellValueFactory(new PropertyValueFactory<>("age"));
        purchase_coi_quantify.setCellValueFactory(new PropertyValueFactory<>("quantify"));
        purchase_coi_price.setCellValueFactory(new PropertyValueFactory<>("price"));

        Purchase_tableView.setItems(purchaseList);

    }





    public void logout(){
        try{
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to logout?");

            Optional<ButtonType>option = alert.showAndWait();

            if(option.get().equals(ButtonType.OK)){
                logout.getScene().getWindow().hide();
                Parent root = FXMLLoader.load(getClass().getResource("logIn.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);

                root.setOnMousePressed((MouseEvent event) ->{
                    x = event.getSceneX();
                    y = event.getSceneY();
                });

                root.setOnMouseDragged((MouseEvent event) ->{
                    stage.setX(event.getSceneX()-x);
                    stage.setY(event.getSceneY()-y);

                    stage.setOpacity(.8);
                });

                root.setOnMouseReleased((MouseEvent event)->{
                    stage.setOpacity(1);
                });



                stage.setScene(scene);
                stage.show();
            }


        }catch(Exception e){e.printStackTrace();}
    }


    public void close(){
        System.exit(0);
    }

    public void minimize(){
        Stage stage = (Stage)main_form.getScene().getWindow();
        stage.setIconified(true);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        homeDisplayAP();
        homeDisplayTI();
        homeDisplayTC();

        addPetsShowListData();
        addPetsSexList();

        purchase_petid();
        purchaseBeerd();
        purchaseSpinner();
        purchaseShowListData();
        purchaseDisplayTotal();


    }
}