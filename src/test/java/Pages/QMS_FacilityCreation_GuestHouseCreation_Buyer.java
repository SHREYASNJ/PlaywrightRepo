package Pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import org.testng.Assert;
import com.microsoft.playwright.Dialog;
import org.testng.Assert;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class QMS_FacilityCreation_GuestHouseCreation_Buyer {
    Page page;
    QMS_Faclitiy_Alerts alertsHandle;
    FrameLocator rightFrame;
    // Configuration properties
    private final Properties properties = new Properties();
    // Image paths
    private Path photo1;
    private Path photo2;

    private static final String CreateProp="#AvlProperty";
    private static final String AddNewPropertyButton = "Add New Property";
    private static final String Header = "Create New Property";
    private static final String ModuleDP = "#module-select";
    private static final String Property_Type = "#property-type-select";
    private static final String prop_Name = "#property-name";
    private static final String RegionDP = "select[name='regionId']";
    private static final String Sector = "e.g., Sector 2";
    private static final String state = "#state-select";
    private static final String LocationPlaceholder = "e.g., Near SBI bank, opp KV school";
    private static final String Incharge_Name = "#hallInchargeName";
    private static final String Contact_Details = "#hallContactDetails";
    private static final String Auxiliary_Area = "#hallAuxiliaryArea";
    private static final String Description = "Provide a brief description of this property";
    private static final String save_Button = "#btnSaveDraft";
    private static final String prop_Region = "#property-region-select";
    private static final String estate = "#property-estate-select";
    private static final String physicaladdressPlaceholder = "Enter complete address with landmarks...";
    private static final String add_Block_Button ="#btn-add-block";
    private static final String blocknamePlaceholder ="e.g., Main Block";
    private static final String blockcodePlaceholder ="e.g., BLK-A";
    private static final String Floors ="input[name='blockFloors_0']";
    private static final String BlockName1 = "select[name='roomBlockId_0']";
    private static final String OptionValue ="option";
    private static final String floorValue ="select[name='roomFloor_0']";
    private static final String Room_Numbers="e.g., 101";
    private static final String rmType="select[name='roomTypeId_0']";
    private static final String rmPrice="select[name='roomPrice_0']";
    private static final String bedCount ="input[name='bedCount_0']";
    private static final String Bed_Type="#bed-type-select";
    private static final String Room_View="button[data-pill-value='courtyard_view']";
    private static final String Policies="button[data-pill-value='smoking_allowed']";
    private static final String Quick_Features="button[data-feature='balcony']";
    private static final String UploadphotoSelector ="#textfield10basic";
    private static final String amenityID="input[name='amenityIds']";
    private static final String PubProp="Publish Property";
    private static final String AvalProp="Available for booking";
    private static final String searchprop="#quarterSearchInput";
    private static final String rightframe = "iframe[name='right']";
    private static final String genInfo_Tab = "1. General Info";
    private static final String dp_Selected = "option:checked";
    private static final String location_Tab = "2. Location";
    private static final String blocksFloorsDetailsTab="3. Blocks & Floors";
    private static final String rooms_Tab="4. Rooms";
    private static final String images_Tab="5. Images";
    private static final String pricing_Tab="6. Pricing";
    public static final String availablepropertiesCardText="AVAILABLE PROPERTIES";


    public QMS_FacilityCreation_GuestHouseCreation_Buyer(Page page)
    {
        this.page=page;
        this.rightFrame = page.frameLocator(rightframe);
        this.alertsHandle=new QMS_Faclitiy_Alerts(page);
        loadConfig();
    }

    public void GuestHouse_addnewProperty()
    {
            Locator AvailableProperty=rightFrame.locator(CreateProp);
            assertThat(AvailableProperty).isVisible();
            assertThat(AvailableProperty).isEnabled();
            AvailableProperty.click();

            Locator createPropLabel = rightFrame.getByRole(AriaRole.HEADING,
                    new FrameLocator.GetByRoleOptions().setName(Header));
            assertThat(createPropLabel).hasText(Header);
    }
    private void loadConfig()
    {
        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("config.properties"))
        {
            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }
            properties.load(input);
            String imageDirectory =
                    properties.getProperty("image.directory");
            if (imageDirectory == null || imageDirectory.isBlank()) {
                throw new RuntimeException("image.directory is missing");
            }
            photo1 = Paths.get(imageDirectory, "PROPERTYPHOTO1.jpg");
            photo2 = Paths.get(imageDirectory, "PROPERTYPHOTO2.jpg");
            // Verify image files exist
            if (!Files.isRegularFile(photo1)) {
                throw new RuntimeException("Image not found: " + photo1);
            }
            if (!Files.isRegularFile(photo2)) {
                throw new RuntimeException("Image not found: " + photo2);
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to load configuration", e);
        }
    }

    public void scrolltoTOP()
    {
        // Scroll to the top of the iframe
        rightFrame.locator("body")
                .evaluate("element => element.scrollTo(0, 0)");
    }

    public void Create_GeneralInfo(String Module_Name, String Property_Value
            , String PropName, String Region_Name, String SectorName, String IndianState
            , String LocationName, String GH_InchargeName, String ContactValue, String auxArea_Value
            , String DescriptionValue, String PropAlert)
    {
        Locator GeneralInfo = rightFrame.getByRole(AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                .setName(genInfo_Tab));
        GeneralInfo.click();

        Locator Module = rightFrame.locator(ModuleDP);
        Module.selectOption(new SelectOption().setLabel(Module_Name));
        assertThat(Module.locator(dp_Selected))
                .hasText(Module_Name);

        Locator propType = rightFrame.locator(Property_Type);
        propType.selectOption(new SelectOption().setLabel(Property_Value));
        assertThat(propType.locator(dp_Selected))
                .hasText(Property_Value);

        Locator propertyName = rightFrame.locator(prop_Name);
        propertyName.fill(PropName);
        assertThat(propertyName).hasValue(PropName);

        Locator Region = rightFrame.locator(RegionDP);

        // Scroll until the textbox is visible
        Region.scrollIntoViewIfNeeded();
        Region.selectOption(new SelectOption().setLabel(Region_Name));
        assertThat(Region.locator(dp_Selected))
                .hasText(Region_Name);

        Locator sector = rightFrame.getByPlaceholder(Sector);
        sector.scrollIntoViewIfNeeded();
        sector.fill(SectorName);
        assertThat(sector).hasValue(SectorName);

        Locator stateName = rightFrame.locator(state);
        stateName.scrollIntoViewIfNeeded();
        stateName.selectOption(new SelectOption().setLabel(IndianState));
        assertThat(stateName.locator(dp_Selected))
                .hasText(IndianState);

        Locator locationName = rightFrame.getByPlaceholder(LocationPlaceholder);
        locationName.scrollIntoViewIfNeeded();
        locationName.fill(LocationName);
        assertThat(locationName).hasValue(LocationName);

        Locator inchargeName = rightFrame.locator(Incharge_Name);
        inchargeName.scrollIntoViewIfNeeded();
        inchargeName.fill(GH_InchargeName);
        assertThat(inchargeName).hasValue(GH_InchargeName);

        Locator Contact = rightFrame.locator(Contact_Details);
        Contact.scrollIntoViewIfNeeded();
        Contact.fill(ContactValue);
        assertThat(Contact).hasValue(ContactValue);

        Locator aux_Area = rightFrame.locator(Auxiliary_Area);
        aux_Area.scrollIntoViewIfNeeded();
        aux_Area.fill(auxArea_Value);
        assertThat(Contact).hasValue(auxArea_Value);

        Locator desc = rightFrame.getByPlaceholder(Description);
        desc.scrollIntoViewIfNeeded();
        desc.fill(DescriptionValue);
        assertThat(desc).hasValue(DescriptionValue);

        scrolltoTOP();

        Locator saveBttn = rightFrame.locator(save_Button);
        assertThat(saveBttn).isVisible();
        assertThat(saveBttn).isEnabled();
        saveBttn.click();

        alertsHandle.alert(PropAlert);
    }


    public void Create_Location_Details(String PropRegion, String estate_Name,
                                        String physicaladdressValue, String PropAlert)
    {
        scrolltoTOP();

        Locator Location_Details = rightFrame.getByRole(AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                .setName(location_Tab));
        Location_Details.click();

        Locator regionSelect = rightFrame.locator(prop_Region);
        regionSelect.selectOption(new SelectOption().setLabel(PropRegion));
        assertThat(regionSelect.locator(dp_Selected))
                .hasText(PropRegion);

        Locator prop_estate = rightFrame.locator(estate);
        prop_estate.selectOption(new SelectOption().setLabel(estate_Name));
        assertThat(prop_estate.locator(dp_Selected))
                .hasText(estate_Name);

        Locator physicalAddress = rightFrame.getByPlaceholder(physicaladdressPlaceholder);
        physicalAddress.fill(physicaladdressValue);

        scrolltoTOP();

        Locator saveBttn = rightFrame.locator(save_Button);
        assertThat(saveBttn).isVisible();
        assertThat(saveBttn).isEnabled();
        saveBttn.click();

        alertsHandle.alert(PropAlert);

    }

    public void Create_Blocks_Floors_Structure(String Block, String Code
            , String Number_of_Floors, String PropAlert)
    {
        scrolltoTOP();

        Locator Blocks_Floors = rightFrame.getByRole(AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                .setName(blocksFloorsDetailsTab));
        Blocks_Floors.click();

     Locator addBlock=rightFrame.locator(add_Block_Button);
        addBlock.click();

        Locator blockName=rightFrame.getByPlaceholder(blocknamePlaceholder);
        blockName.fill(Block);
        assertThat(blockName).hasValue(Block);

        Locator blockCode=rightFrame.getByPlaceholder(blockcodePlaceholder);
        blockCode.fill(Code);
        assertThat(blockCode).hasValue(Code);

        Locator Numberof_Floors= rightFrame.locator(Floors);
        Numberof_Floors.fill(Number_of_Floors);
        assertThat(Numberof_Floors).hasValue(Number_of_Floors);

        scrolltoTOP();

        Locator saveBttn = rightFrame.locator(save_Button);
        assertThat(saveBttn).isVisible();
        assertThat(saveBttn).isEnabled();
        saveBttn.click();

        alertsHandle.alert(PropAlert);
    }
    public void Create_Rooms(String Block, String Code
            , String Number_of_Floors, String room_Number, String room_Type, String room_Price,
                             String Bed_Value, String PropAlert, String BedType)
    {
        scrolltoTOP();

        Locator Rooms_Select = rightFrame.getByRole(AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                .setName(rooms_Tab));
        Rooms_Select.click();

        Locator BlockName= rightFrame.locator(BlockName1);
        String blockValue = BlockName.locator(OptionValue)
                .nth(1)
                .textContent()
                .trim();
        BlockName.selectOption(new SelectOption().setLabel(blockValue));
        assertThat(BlockName).hasValue(blockValue);

        Locator floorName=rightFrame.locator(floorValue);
        String floorValue = floorName.locator(OptionValue)
                .nth(1)
                .textContent()
                .trim();
        floorName.selectOption(new SelectOption().setLabel(floorValue));
        assertThat(floorName).hasValue(floorValue);

       Locator roomNumber= rightFrame.getByPlaceholder(Room_Numbers);
        roomNumber.fill(room_Number);
        assertThat(roomNumber).hasValue(room_Number);

        Locator type= rightFrame.locator(rmType);
        type.selectOption(new SelectOption().setLabel(room_Type));
        assertThat(type.locator(dp_Selected))
                .hasText(room_Type);

        Locator roomPrice=rightFrame.locator(rmPrice);
        roomPrice.fill(room_Price);
        assertThat(roomPrice).hasValue(room_Price);

        Locator bed_Count=rightFrame.locator(bedCount);
        bed_Count.scrollIntoViewIfNeeded();
        bed_Count.fill(Bed_Value);
        assertThat(bed_Count).hasValue(Bed_Value);

        Locator bedType = rightFrame.locator(Bed_Type);
        bedType.selectOption(new SelectOption().setLabel(BedType));
        assertThat(bedType.locator(dp_Selected))
                .hasText(BedType);

        Locator courtyardView = rightFrame.locator(Room_View).first();
        courtyardView.scrollIntoViewIfNeeded();
        courtyardView.click();

        Locator Smoking = rightFrame.locator(Policies).first();
        Smoking.scrollIntoViewIfNeeded();
        Smoking.click();

        Locator quickFeature = rightFrame.locator(Quick_Features).first();
        quickFeature.scrollIntoViewIfNeeded();
        quickFeature.click();

        scrolltoTOP();

        Locator saveBttn = rightFrame.locator(save_Button);
        assertThat(saveBttn).isVisible();
        assertThat(saveBttn).isEnabled();
        saveBttn.click();

        alertsHandle.alert(PropAlert);
    }

    public void Upload_Images(String PropAlert)
    {
        rightFrame.locator("body")
                .evaluate("element => element.scrollTo(0, 0)");
        Locator Images = rightFrame.getByRole(
                AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                        .setName(images_Tab)
        );
        Images.click();
        Locator uploadPhotos = rightFrame.locator(UploadphotoSelector);
        // Upload both images
        uploadPhotos.setInputFiles(new Path[]{
                photo1,
                photo2
        });
        scrolltoTOP();

        Locator saveBttn = rightFrame.locator(save_Button);
        assertThat(saveBttn).isVisible();
        assertThat(saveBttn).isEnabled();
        saveBttn.click();
        alertsHandle.alert(PropAlert);
    }

    public void Create_pricing(String PropAlert)
    {
        scrolltoTOP();

        Locator Pricing = rightFrame.getByRole(AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                .setName(pricing_Tab));
        Pricing.click();

       Locator Property_Amenities = rightFrame.locator(amenityID);
        Property_Amenities.first().scrollIntoViewIfNeeded();

        for (int i = 0; i < Property_Amenities.count(); i++)
        {
            Property_Amenities.nth(i).check();
        }

        scrolltoTOP();

        Locator saveBttn = rightFrame.locator(save_Button);
        assertThat(saveBttn).isVisible();
        assertThat(saveBttn).isEnabled();
        saveBttn.click();

        alertsHandle.alert(PropAlert);

    }
    public void Publish_Property(String PropName)
    {
        scrolltoTOP();

        Locator Publish_Button = rightFrame.getByRole(AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                        .setName(PubProp));
        assertThat(Publish_Button).hasCount(2);
        assertThat(Publish_Button.nth(1)).isVisible();
        assertThat(Publish_Button.nth(1)).isEnabled();
        Publish_Button.nth(1).click();

        Locator availPropCard = rightFrame.getByText(availablepropertiesCardText,
                new FrameLocator.GetByTextOptions().setExact(true));
        assertThat(availPropCard).isVisible();
        availPropCard.click();

        Locator search=rightFrame.locator(searchprop);
        assertThat(search).isVisible();
        assertThat(search).isEnabled();
        search.fill(PropName);

        Locator hallResult = rightFrame.getByText(PropName,
                new FrameLocator.GetByTextOptions().setExact(true));
        assertThat(hallResult).isVisible();
    }
    }
    }