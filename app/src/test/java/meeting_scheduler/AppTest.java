// Package  - DO Not Change
// ############################################################
package meeting_scheduler;
// ############################################################


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import javafx.stage.Stage;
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

    


    @Override 
    public void start(Stage ApplicationStage) throws Exception {
        
        // initializes global messages
        MeetingScheduler.mainMessageInit();
        
        // start the application for unit testing
        ManageAppWindow testApp = new ManageAppWindow();

        testApp.start(ApplicationStage);
            
    }



    /**
     * MAIN MENU SCENE TESTS
     * - Testing to ensure all ui components are in the main menu, in the correct position and can be used
     */
    @Nested
    @DisplayName("MAIN MENU SCENE TESTS")
    class MAINMENUSCENETESTS {

        /**
         * TODO:
         * 
         * 1. All buttons exist
         * 
         * 2. all buttons are in the correct location
         * 
         * 3. All buttons are the correct size
         * 
         * 4. All buttons can be clicked by the user
         * 
         */

        // Button testButtonMenu = lookup("#" + DataSceneIDs.MAIN_BUTN_CLSE).queryButton();
        // RUN  C:\Users\Under\Desktop\programmingprojects\Java projects\Meeting_Scheduler
        // TEST C:\Users\Under\Desktop\programmingprojects\Java projects\Meeting_Scheduler\app
        //

        /**
         * Verifies the existence of all buttons on the main menu scene
         */
        @Test
        @DisplayName("Button Existence Test")
        void buttonExistence() {
            
            // use lookup with testfx
            // assertNotNull(testButtonMenu);
        }

        /**
         * Verifies that all buttons are within their correct locations on the main menu scene
         */
        @Test
        @DisplayName("Button Location Test")
        void buttonLocationTest() {

        }

        /**
         * Verifies the buttons graphical positions and properites
         */
        @Test
        @DisplayName("Button Graphical Test")
        void buttonGraphicsTest() {

        }

        /**
         * 
         */
        @Test
        @DisplayName("Button Property Test")
        void buttonPropertyTest() {

        }



    } // MAINMENUSCENETESTS {}





    /**
     * SCENE CHANGE TESTS
     * - Testing to ensure UI components allow changes between all scene
     */
    @Nested
    @DisplayName("SCENE CHANGE TESTS")
    class SCENECHANGETESTS {

        /**
         * 
         * TODO:
         * 
         * Goup A:
         * 1. Main menu to instruction page
         * 2. instruction page to main menu
         * 
         * Group B:
         * 1. Main menu to DataCard Page
         * 2. Datacard page to main menu
         * 
         * Group C:
         * 1. Main Menu to Scheduling Page
         * 2. Scheduling Page to Main menu
         * 
         */


        @Nested
        class instructionSceneTest {

            @Test
            void toInstruction() {

            }

            void fromInstruction() {

            }
        } // instructionSceneTest{}

        @Nested
        class DataCardSceneTest {

            @Test
            void toDataCard() {

            }

            @Test
            void fromDataCard() {
                
            }

        } // DataCardSceneTest{}

        @Nested
        class SchedulingSceneTest {

            @Test
            void toScheduling() {

            }

            @Test
            void fromScheduling() {
                
            }

        } // SchedulingSceneTest{}

    } // SCENECHANGETESTS{}





    /**
     * INSTRUCTION SCENE TESTS
     * - ensure UI components of the instruction page scene are correctly formatted and in there correct positions
     */
    @Nested
    @DisplayName("INSTRUCTION SCENE TESTS")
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





} // TEST_ALL_FullTest {}