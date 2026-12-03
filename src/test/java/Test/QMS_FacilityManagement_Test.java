package Test;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.QMS_FacilityCreation_GuestHouseCreation_Buyer;
import Pages.QMS_FacilityManagement_HallCreation_Buyer;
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
}