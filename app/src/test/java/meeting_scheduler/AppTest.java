// Package  - DO Not Change
// ############################################################
package meeting_scheduler;
// ############################################################

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxAssert;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import javafx.application.Platform;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import meeting_scheduler.SceneManagement.DataSceneIDs;
import meeting_scheduler.SystemManagement.ManageAppWindow;
// ############################################################



@DisplayName("MEETING SCHEDULER UNIT TESTS")
class AppTest extends ApplicationTest {


    /**
     * TEST GROUPS
     * 
     * 1. APPLICATION TESTS
     * - Testing general application startup and exit operations
     * 
     * 
     * 2. MAIN MENU SCENE TESTS
     * - Testing to ensure all ui components are in the main menu, in the correct position and can be used
     * 
     * 3. SCENE CHANGE TESTS
     * - Testing to ensure UI components allow changes between all scenes
     * 
     * 4. INSTRUCTION SCENE TESTS
     * - ensure UI components of the instruction page scene are correctly formatted and in there correct positions
     * 
     * 5. DATACARD SCENE TESTS
     * A. ensure all UI components can be interacted with in their full capacity
     * B. ensure all components limit input data to acceptable parameters
     * C. test each combination of input data to ensure datacards are only created when all paramters are entered with acceptable values
     * D. Ensure datacards are entered with correct data
     * D. Ensure multiple dataCards can be created
     * E. Ensure datacards can be deleted
     * 
     * 6. SCHEDULE SCENE TESTS
     * A. ensure all UI components can be interacted with in their full capacity
     * B. ensure all components limit input data to acceptable parameters
     * C. test if schedules can be created with various ammounts of individuals
     * D. test schedule creation for each UI input components, ensure correct scheduling
     * E. test schedule creation for each combination of ui components,  ensure correct scheduling
     * 
     */

    
    private Scene TestingScene;

    @Override 
    public void start(Stage ApplicationStage) throws Exception {
        
        // initializes global messages
        MeetingScheduler.mainMessageInit();
        
        // start the application for unit testing
        ManageAppWindow testApp = new ManageAppWindow();

        testApp.start(ApplicationStage);

        TestingScene = ApplicationStage.getScene();
            
    } // start()


    @BeforeAll
    static void StopSystemPrint() {
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
    }

    /** 
     * - Testing to ensure all ui components are in the main menu, in the correct position and can be used
     */
    @Nested
    @DisplayName("MAIN MENU SCENE TESTS")
    @SuppressWarnings("unused")
    class MAINMENUSCENETESTS {


        /**
         * Verifies for all buttons within the aim menu scene
         * - They exist
         * - They are visible
         * - They can function
         * - they can be clicked
         * - they are viewable to the user
         * 
         */
        @Test
        @DisplayName("Button Information Test")
        void ButtonFunctionalityTest() {

            // Main menu scene retrieval
            Scene   testSceneMainMenu = TestingScene;

            // Scene coordinates
            final Point2D WindowSizeTopLeft   = new Point2D(0, 0);
            final Point2D WindowSizeBotRight  = new Point2D(testSceneMainMenu.getWidth(), testSceneMainMenu.getHeight());

            // stores button node coordinates for the top left position and bottom right position
            Point2D posTopLeft;
            Point2D posBotRight;
            
            
            // BUTTON - Program close
            // ############################################################
            Button testButtonCLSE = lookup("#" + DataSceneIDs.MAIN_BUTN_CLSE).queryButton();    // Assign Button
            
            posTopLeft  = testButtonCLSE.localToScene(0,0);
            posBotRight = testButtonCLSE.localToScene(testButtonCLSE.getWidth(),testButtonCLSE.getHeight());

            // functionality
            Assertions.assertNotNull(testButtonCLSE);                               // Check not null
            FxAssert.verifyThat(testButtonCLSE, NodeMatchers.isVisible());          // is visible
            FxAssert.verifyThat(testButtonCLSE, NodeMatchers.isEnabled());          // if enabled   ->  can function                      
            Assertions.assertFalse(testButtonCLSE.isMouseTransparent());            // return true  ->  mouse can interact with the button
            
            // Position
            Assertions.assertTrue(WindowSizeTopLeft.getX() < posTopLeft.getX());    // top left coordinates are within scene size
            Assertions.assertTrue(WindowSizeTopLeft.getY() < posTopLeft.getX());    // (i.e greater than (0,0)) 
            Assertions.assertTrue(WindowSizeBotRight.getX() > posBotRight.getX());  // bottom right coordinates are within scene size
            Assertions.assertTrue(WindowSizeBotRight.getY() > posBotRight.getY());  // (i.e less than scene width and height)
            // ############################################################



            // BUTTON - DataCard page
            // ############################################################
            Button testButtonCARD = lookup("#" + DataSceneIDs.MAIN_BUTN_CARD).queryButton();    // Assign Button 
            
            posTopLeft  = testButtonCARD.localToScene(0,0);
            posBotRight = testButtonCARD.localToScene(testButtonCARD.getWidth(),testButtonCARD.getHeight());

            // functionality
            Assertions.assertNotNull(testButtonCARD);                               // Check not null
            FxAssert.verifyThat(testButtonCARD, NodeMatchers.isVisible());          // is visible
            FxAssert.verifyThat(testButtonCARD, NodeMatchers.isEnabled());          // if enabled   ->  can function                      
            Assertions.assertFalse(testButtonCARD.isMouseTransparent());            // return true  ->  mouse can interact with the button
            
            // Position
            Assertions.assertTrue(WindowSizeTopLeft.getX() < posTopLeft.getX());    // top left coordinates are within scene size
            Assertions.assertTrue(WindowSizeTopLeft.getY() < posTopLeft.getX());    // (i.e greater than (0,0)) 
            Assertions.assertTrue(WindowSizeBotRight.getX() > posBotRight.getX());  // bottom right coordinates are within scene size
            Assertions.assertTrue(WindowSizeBotRight.getY() > posBotRight.getY());  // (i.e less than scene width and height)
            // ############################################################



            // BUTTON - Instruction Page
            // ############################################################
            Button testButtonINST = lookup("#" + DataSceneIDs.MAIN_BUTN_INST).queryButton();    // Assign Button 
            
            posTopLeft  = testButtonINST.localToScene(0,0);
            posBotRight = testButtonINST.localToScene(testButtonINST.getWidth(),testButtonINST.getHeight());

            // functionality
            Assertions.assertNotNull(testButtonINST);                               // Check not null
            FxAssert.verifyThat(testButtonINST, NodeMatchers.isVisible());          // is visible
            FxAssert.verifyThat(testButtonINST, NodeMatchers.isEnabled());          // if enabled   ->  can function                      
            Assertions.assertFalse(testButtonINST.isMouseTransparent());            // return true  ->  mouse can interact with the button
            
            // Position
            Assertions.assertTrue(WindowSizeTopLeft.getX() < posTopLeft.getX());    // top left coordinates are within scene size
            Assertions.assertTrue(WindowSizeTopLeft.getY() < posTopLeft.getX());    // (i.e greater than (0,0)) 
            Assertions.assertTrue(WindowSizeBotRight.getX() > posBotRight.getX());  // bottom right coordinates are within scene size
            Assertions.assertTrue(WindowSizeBotRight.getY() > posBotRight.getY());  // (i.e less than scene width and height)
            // ############################################################



            // BUTTON - Schedule Page
            // ############################################################
            Button testButtonSCHD = lookup("#" + DataSceneIDs.MAIN_BUTN_SCHD).queryButton();    // Assign Button 
            
            posTopLeft  = testButtonSCHD.localToScene(0,0);
            posBotRight = testButtonSCHD.localToScene(testButtonSCHD.getWidth(),testButtonSCHD.getHeight());

            // functionality
            Assertions.assertNotNull(testButtonSCHD);                               // Check not null
            FxAssert.verifyThat(testButtonSCHD, NodeMatchers.isVisible());          // is visible
            FxAssert.verifyThat(testButtonSCHD, NodeMatchers.isEnabled());          // if enabled   ->  can function                      
            Assertions.assertFalse(testButtonSCHD.isMouseTransparent());            // return true  ->  mouse can interact with the button
            
            // Position
            Assertions.assertTrue(WindowSizeTopLeft.getX() < posTopLeft.getX());    // top left coordinates are within scene size
            Assertions.assertTrue(WindowSizeTopLeft.getY() < posTopLeft.getX());    // (i.e greater than (0,0)) 
            Assertions.assertTrue(WindowSizeBotRight.getX() > posBotRight.getX());  // bottom right coordinates are within scene size
            Assertions.assertTrue(WindowSizeBotRight.getY() > posBotRight.getY());  // (i.e less than scene width and height)
            // ############################################################

        } // buttonExistence()



    } // MAINMENUSCENETESTS {}





    /**
     * SCENE CHANGE TESTS
     * - Testing to ensure UI components allow changes between all scene
     */
    @Nested
    @DisplayName("SCENE CHANGE TESTS")
    @SuppressWarnings("unused")
    class SCENECHANGETESTS {



        @Test
        @DisplayName("Scene Change between main menu and Intruction scenes")
        void ScenChangeInstruction() {

            // Main menu scene
            // ############################################################
            Platform.runLater(() -> {                                                                                                                        
                Button testButtonINST = lookup("#" + DataSceneIDs.MAIN_BUTN_INST).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonINST);                                           // Assert existence
                testButtonINST.fire();                                                              // Fire button
            });  
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();

            // Instruction Scene
            // ############################################################
            // ensure the scene has enough time to change to the next one TODO: may chnage the time to a class variable
            try {
                WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS, () -> !lookup("#" + DataSceneIDs.INST_BUTN_MENU).tryQuery().isEmpty());
            } catch (TimeoutException e) {
                // TODO: Possibly Input message
                e.printStackTrace();
            }
            
            Platform.runLater(() -> {
                Button testButtonRTRN = lookup("#" + DataSceneIDs.INST_BUTN_MENU).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonRTRN);                                           // Assert existence          
                testButtonRTRN.fire();                                                              // Fire button  
            });              
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();

            // Main menu scene
            // ############################################################
            // ensure the scene has enugh time to change to the next one TODO: may chnage the time to a class variable
            try {                                                                                                                     
                WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS, () -> !lookup("#" + DataSceneIDs.MAIN_BUTN_CLSE).tryQuery().isEmpty());
            } catch (TimeoutException e) {                                                                                            
                // TODO: Possibly Input message
                e.printStackTrace();
            }
            Platform.runLater(() -> { 
                // this button only exists in the main menu scene
                // DO NOT CLICK THE BUTTON -> it may cause problems in the testing environment
                Button testButtonCLSE = lookup("#" + DataSceneIDs.MAIN_BUTN_CLSE).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonCLSE);                                           // Assert existence     
            });     
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();


        } // ScenChangeInstruction()



        @Test
        @DisplayName("Scene Change between main menu and DataCard scenes")
        void ScenChangeDataCard() {
            
            WaitForAsyncUtils.waitForFxEvents();

            // Main menu scene
            // ############################################################
            Platform.runLater(() -> {                                                                                                                        
                Button testButtonINST = lookup("#" + DataSceneIDs.MAIN_BUTN_CARD).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonINST);                                           // Assert existence
                testButtonINST.fire();                                                              // Fire button
            });  
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();

            // DataCard Scene
            // ############################################################
            // ensure the scene has enough time to change to the next one TODO: may chnage the time to a class variable
            try {                                                                                                                     
                WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS, () -> !lookup("#" + DataSceneIDs.DATA_BUTN_MENU).tryQuery().isEmpty());
            } catch (TimeoutException e) {                                                                                            
                // TODO: Possibly Input message
                e.printStackTrace();
            } 
            Platform.runLater(() -> {
                Button testButtonRTRN = lookup("#" + DataSceneIDs.DATA_BUTN_MENU).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonRTRN);                                           // Assert existence          
                testButtonRTRN.fire();                                                              // Fire button  
            });              
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();

            // Main menu scene
            // ############################################################
            // ensure the scene has enugh time to change to the next one TODO: may chnage the time to a class variable
            try {                                                                                                                     
                WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS, () -> !lookup("#" + DataSceneIDs.MAIN_BUTN_CLSE).tryQuery().isEmpty());
            } catch (TimeoutException e) {                                                                                            
                // TODO: Possibly Input message
                e.printStackTrace();
            }
            Platform.runLater(() -> { 
                // this button only exists in the main menu scene
                // DO NOT CLICK THE BUTTON -> it may cause problems in the testing environment
                Button testButtonCLSE = lookup("#" + DataSceneIDs.MAIN_BUTN_CLSE).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonCLSE);                                           // Assert existence     
            });     
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();

        } // ScenChangeDataCard()



        @Test
        @DisplayName("Scene Change between main menu and Scheduler scenes")
        void ScenChangeSchedule() {
            
            WaitForAsyncUtils.waitForFxEvents();

            // Main menu scene
            // ############################################################
            Platform.runLater(() -> {                                                                                                                        
                Button testButtonINST = lookup("#" + DataSceneIDs.MAIN_BUTN_SCHD).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonINST);                                           // Assert existence
                testButtonINST.fire();                                                              // Fire button
            });  
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();

            // Schedule Scene
            // ############################################################
            // ensure the scene has enough time to change to the next one TODO: may chnage the time to a class variable
            try {                                                                                                                     
                WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS, () -> !lookup("#" + DataSceneIDs.SCHD_BUTN_MENU).tryQuery().isEmpty());
            } catch (TimeoutException e) {                                                                                            
                // TODO: Possibly Input message
                e.printStackTrace();
            } 
            Platform.runLater(() -> {
                Button testButtonRTRN = lookup("#" + DataSceneIDs.SCHD_BUTN_MENU).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonRTRN);                                           // Assert existence          
                testButtonRTRN.fire();                                                              // Fire button  
            });              
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();

            // Main menu scene
            // ############################################################
            // ensure the scene has enugh time to change to the next one TODO: may chnage the time to a class variable
            try {                                                                                                                     
                WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS, () -> !lookup("#" + DataSceneIDs.MAIN_BUTN_CLSE).tryQuery().isEmpty());
            } catch (TimeoutException e) {                                                                                            
                // TODO: Possibly Input message
                e.printStackTrace();
            }
            Platform.runLater(() -> { 
                // this button only exists in the main menu scene
                // DO NOT CLICK THE BUTTON -> it may cause problems in the testing environment
                Button testButtonCLSE = lookup("#" + DataSceneIDs.MAIN_BUTN_CLSE).queryButton();    // Assign Scene change button
                Assertions.assertNotNull(testButtonCLSE);                                           // Assert existence     
            });     
            // ############################################################

            WaitForAsyncUtils.waitForFxEvents();

        } // ScenChangeSchedule()


    } // SCENECHANGETESTS{}





    /**
     * INSTRUCTION SCENE TESTS
     * - ensure UI components of the instruction page scene are correctly formatted and in their correct positions
     */
    @Nested
    @DisplayName("INSTRUCTION SCENE TESTS")
    @SuppressWarnings("unused")
    class INSTRUCTIONSCENETESTS {
        
        /**
         * TODO: 
         * 
         * 1. TEXT
         * 2. Scroll Pane use
         * 
         */

    } // INSTRUCTIONSCENETESTS{}





    /**
     * DATACARD SCENE TESTS
     * A. ensure all UI components can be interacted with in their full capacity
     * B. ensure all components limit input data to acceptable parameters
     * C. test each combination of input data to ensure datacards are only created when all paramters are entered with acceptable values
     * D. Ensure datacards are entered with correct data
     * D. Ensure multiple dataCards can be created
     * E. Ensure datacards can be deleted
     */
    @Nested
    @DisplayName("DATACARD SCENE TESTS")
    @SuppressWarnings("unused")
    class DATACARDSCENETESTS {

        /**
         * TODO:
         * 
         * GROUP A (UI COMPONENTS) :
         * 1. ONE TEST per UI COMPONENT
         * 2. Combination of components
         * 
         * GROUP B (UI COMPONENT INPUTS)
         * 1. for each UI component make a test for each type of input accounting for min/max values as
         * well as different/incorrect values
         * 
         * GROUP C (DATACARD CREATION):
         * 1. for each combination of inputs try to create a datacard, ensuring one can only be created when all 
         * inputs are entered correctly.
         * 
         * GROUP D (DATACARD CHECKING):
         * 1. create multiple datacards with various attributes
         * 
         * GROUP E (DATACARD DELETION):
         * 1. Ensure datacards can be deleted without effecting othercards or their order relative to one another
         * 
         */

    } // DATACARDSCENETESTS{}





    /**
     * SCHEDULE SCENE TESTS
     * A. ensure all UI components can be interacted with in their full capacity
     * B. ensure all components limit input data to acceptable parameters
     * C. test if schedules can be created with various ammounts of individuals
     * D. test schedule creation for each UI input components, ensure correct scheduling
     * E. test schedule creation for each combination of ui components,  ensure correct scheduling
     */
    @Nested
    @DisplayName("SCHEDULE SCENE TESTS")
    @SuppressWarnings("unused")
    class SCHEDULESCENETESTS {

        /**
         * GROUP A (UI COMPONENT INTERACTION):
         * 1. test that each individual component can be interacted with
         * 
         * GROUP B (UI COMPONENT INPUTS):
         * 1. ensure all components limit interaction or data input to accepable parameters
         * 
         * GROUP C (SCHEDULE CREATION):
         * 1. test if a schedule can be created
         * 
         * 2. test if schedules can be created based on each individual parameter set
         * 
         * 3. test for all ocmbinations of parameter input set
         */

    } // SCHEDULESCENETESTS{}
    
    
    
    // } //GUITESTS {}





} // TEST_ALL_FullTest {}