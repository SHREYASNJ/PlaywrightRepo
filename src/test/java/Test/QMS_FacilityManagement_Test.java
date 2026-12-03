package Test;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.QMS_FacilityCreation_GuestHouseCreation_Buyer;
import Pages.QMS_FacilityManagement_HallCreation_Buyer;
import Pages.QMS_CheckIn_CheckOut_Buyer_Hall;
import Pages.QMS_CheckIn_CheckOut_Buyer_GuestHouse;
import Pages.QMS_GuestHouseRequest_Employee;
import Pages.QMS_HallRequest_EO;
import Pages.QMS_Left_Menu;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

public class QMS_FacilityManagement_Test extends BaseTest {

    @DataProvider(name = "jsonData")
    public Object[][] testData() throws IOException {
        return DataProviderUtil.jsonData("/src/test/resources/testData_TW.json");
    }

    @Test(dataProvider = "jsonData", groups = {"framework"})
    public void createGuestHouse_and_Hall(HashMap<String, String> data) {
        HomePage home = new HomePage(page, baseurl);
        LoginPage login = home.LogintoApplication(data.get("Home_Page_Title"));

        login.Login_Page(
                data.get("UN"),
                data.get("PW"),
                data.get("Activity"),
                data.get("Title")
        );

        new QMS_Left_Menu(page).Left_Menu(data.get("MenuName"));

        QMS_FacilityCreation_GuestHouseCreation_Buyer guestHouse =
                new QMS_FacilityCreation_GuestHouseCreation_Buyer(page);
        guestHouse.GuestHouse_addnewProperty();
        guestHouse.Create_GeneralInfo(
                data.get("Module_Name"),
                data.get("Property_Value"),
                data.get("PropName"),
                data.get("Region_Name"),
                data.get("SectorName"),
                data.get("IndianState"),
                data.get("LocationName"),
                data.get("GH_InchargeName"),
                data.get("ContactValue"),
                data.get("auxArea_Value"),
                data.get("DescriptionValue"),
                data.get("PropAlert")
        );
        guestHouse.Create_Location_Details(
                data.get("PropRegion"),
                data.get("estate_Name"),
                data.get("physicaladdressValue"),
                data.get("PropAlert")
        );
        guestHouse.Create_Blocks_Floors_Structure(
                data.get("Block"),
                data.get("Code"),
                data.get("Number_of_Floors"),
                data.get("PropAlert")
        );
        guestHouse.Create_Rooms(
                data.get("Block"),
                data.get("Code"),
                data.get("Number_of_Floors"),
                data.get("room_Number"),
                data.get("proptypedrpDown"),
                data.get("room_Price"),
                data.get("Bed_Value"),
                data.get("PropAlert"),
                data.get("BedType")
        );
        guestHouse.Upload_Images(data.get("PropAlert"));
        guestHouse.Create_pricing(data.get("PropAlert"));
        guestHouse.Publish_Property(data.get("PropName"));

        QMS_FacilityManagement_HallCreation_Buyer hall =
                new QMS_FacilityManagement_HallCreation_Buyer(page);
        hall.create_Prop();
        hall.create_Hall(
                data.get("Module_Name"),
                data.get("Property_Value1"),
                data.get("HallName"),
                data.get("Region_Name"),
                data.get("SectorName"),
                data.get("IndianState"),
                data.get("LocationName"),
                data.get("GH_InchargeName"),
                data.get("ContactValue"),
                data.get("auxArea_Value"),
                data.get("DescriptionValue"),
                data.get("PropAlert")
        );
        hall.Create_HallLocation_Details(
                data.get("PropRegion"),
                data.get("estate_Name"),
                data.get("physicaladdressValue"),
                data.get("PropAlert")
        );
        hall.Create_HALL_Details(
                data.get("hallseatingValue"),
                data.get("DininghallseatingValue"),
                data.get("guestroomsValue"),
                data.get("acRoomsValue"),
                data.get("nonacRoomsValue"),
                data.get("twowheelerparkingValue"),
                "",
                "",
                "",
                "",
                data.get("PropAlert"),
                data.get("availableFacility1"),
                data.get("availableFacility2")
        );
        hall.Upload_Images(data.get("PropAlert"));
        hall.Publish_Property(data.get("HallName"));
    }

    @Test(
            dataProvider = "jsonData",
            groups = {"framework"},
            dependsOnMethods = "createGuestHouse_and_Hall"
    )
    public void createHallRequestAsEstateOfficer(HashMap<String, String> data) {
        HomePage home = new HomePage(page, baseurl);
        LoginPage login = home.LogintoApplication(data.get("Home_Page_Title"));

        login.Login_Page(
                data.get("UN"),
                data.get("PW"),
                data.get("Activity"),
                data.get("Title")
        );

        new QMS_Left_Menu(page).Left_Menu(data.get("MenuName"));

        QMS_HallRequest_EO hallRequest = new QMS_HallRequest_EO(page);
        hallRequest.thirdpartyhallRequest_EO(
                data.get("HallName"),
                data.get("tpempname_Value1"),
                data.get("tpempMobilenumb_Value1"),
                data.get("tpempemail_Value1"),
                data.get("tp_Designation"),
                data.get("tp_organisation"),
                data.get("tp_specDescrption"),
                data.get("checkinDate"),
                data.get("checkoutDate"),
                data.get("Trans_Value1"),
                data.get("Trans_Value2"),
                data.get("Pay_mode"),
                data.get("Payment_Date"),
                data.get("ddNum"),
                data.get("ddBran"),
                data.get("ddRem"),
                data.get("Bank_Name"),
                data.get("statusPayment"),
                data.get("ddN"),
                data.get("ddB"),
                data.get("ddRm"),
                data.get("instru_Date")
        );
    }

    @Test(
            dataProvider = "jsonData",
            groups = {"framework"},
            dependsOnMethods = "createHallRequestAsEstateOfficer"
    )
    public void createGuestHouseRequestAsEmployee(HashMap<String, String> data) {
        HomePage home = new HomePage(page, baseurl);
        LoginPage login = home.LogintoApplication(data.get("Home_Page_Title"));

        login.Login_Page_Vendor(
                data.get("VendorID"),
                data.get("passwordVend"),
                data.get("Activity"),
                data.get("Title")
        );

        new QMS_Left_Menu(page).Left_Menu(data.get("MenuName"));

        QMS_GuestHouseRequest_Employee guestHouseRequest =
                new QMS_GuestHouseRequest_Employee(page);
        guestHouseRequest.guesthouseRequest_Employee(
                data.get("PropName"),
                data.get("Adult"),
                data.get("Children"),
                data.get("SpeciDescription"),
                data.get("proptypedrpDown"),
                data.get("number_of_Rooms"),
                data.get("booking_Prop_Remarks"),
                data.get("transtype_Value"),
                data.get("transMode_Value"),
                data.get("ddNum"),
                data.get("ddBran"),
                data.get("ddRem"),
                data.get("statusPayment"),
                data.get("Bank_Name")
        );
    }

    @Test(
            dataProvider = "jsonData",
            groups = {"framework"},
            dependsOnMethods = "createGuestHouseRequestAsEmployee"
    )
    public void processHall_and_GuestHouse_CheckInAndCheckOutAsBuyer(HashMap<String, String> data) {
        HomePage home = new HomePage(page, baseurl);
        LoginPage login = home.LogintoApplication(data.get("Home_Page_Title"));

        login.Login_Page(
                data.get("UN"),
                data.get("PW"),
                data.get("Activity"),
                data.get("Title")
        );

        new QMS_Left_Menu(page).Left_Menu(data.get("MenuName"));

        QMS_CheckIn_CheckOut_Buyer_Hall hallBooking =
                new QMS_CheckIn_CheckOut_Buyer_Hall(page);
        hallBooking.hall_earmark_Provision_Buyer(
                data.get("HallName"),
                data.get("sub_Action"),
                data.get("hall_Value"),
                data.get("remarksText")
        );
        hallBooking.hall_process_Checkin_Buyer(
                data.get("HallName"),
                data.get("allottedAction"),
                data.get("hall_Value"),
                data.get("IDProof"),
                data.get("Checkin_Remarks"),
                data.get("PAN_Number")
        );
        hallBooking.hall_process_checkOut_Buyer(
                data.get("HallName"),
                data.get("occupiedAction"),
                data.get("ratingStar")
        );

        QMS_CheckIn_CheckOut_Buyer_GuestHouse guestHouseBooking =
                new QMS_CheckIn_CheckOut_Buyer_GuestHouse(page);
        guestHouseBooking.guesthouse_earmark_Submitted(
                data.get("PropName"),
                data.get("sub_Action"),
                data.get("room_Number"),
                data.get("remarksText")
        );
        guestHouseBooking.guestHouse_process_checkin_Allotted(
                data.get("PropName"),
                data.get("allottedAction"),
                data.get("adults"),
                data.get("Children"),
                data.get("IDProof"),
                data.get("PAN_Number"),
                data.get("Checkin_Remarks")
        );
        guestHouseBooking.guestHouse_process_checkout_Occupied(
                data.get("PropName"),
                data.get("occupiedAction"),
                data.get("ratingStar")
        );
    }
}