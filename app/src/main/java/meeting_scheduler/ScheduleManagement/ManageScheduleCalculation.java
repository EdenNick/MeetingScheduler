// Package  - DO Not Change
// ############################################################
package meeting_scheduler.ScheduleManagement;
// ############################################################

// Imports
// ############################################################
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;

import meeting_scheduler.DataHolder.PreferenceFull;
import meeting_scheduler.DataHolder.PreferenceTime;
import meeting_scheduler.FileManagement.ManageFilePaths;
import meeting_scheduler.FileManagement.ManageJsonFile;
import meeting_scheduler.SystemInfoManager;
import meeting_scheduler.UserInput.InputWeek;
import meeting_scheduler.global;
// ############################################################



public class ManageScheduleCalculation {

    /**
     * INSTRUCTIONS FOR CLASS USE:
     * 
     * 1. Declare new PROG_INFO_SchedulingCalculation() object
     * 
     * 2. Optional - add user preference through any or all of the following methods
     *      a. UpdatePeopleToSchedule()
     *      b. UpdateListNumber()
     *      c. UpdateWeekDays()
     *      d. SetSpecificTime()
     *      e. SetNonSpecificTime()
     *      f. ResetALLPreferences()
     * 
     * 3. call CalculateSchedule() to calculate the schedules for the user
     * 
     * 4. Optional - use any of the methods in step 2. to update the preferences. Call CalculateSchedule() again to recalculate the schedules
     * 
     * 5. use RetrieveSchedule to retrieve the completed schedules. returns LinkedList<PROG_INFO_Schedule>
     */



    // User Input Preferences
    // ############################################################
    private int[]               UserInput_PeopleList;               // IncomingLinkedList of people the user wants scheduled, no operations should be performed on it.
    private boolean             UserPref_IDsProvided    = false;    // If false, a list of people to schedule was not provided, false as default.

    private InputWeek           UserInput_WeekDays;                 // Days the user wants a schedule for, defaults to the whole week.
    private boolean             userPref_SpecificDays   = false;    // boolean true if the user has provided a specific set of days, false otherwise

    private PreferenceTime[]    UserInput_UserTimes;                // LinkedList containing the specified times of the user
    private boolean             UserPref_SpecificTimes  = false;    // boolean if the user wants specified time intervals.
    // ############################################################

    // Program calculation variables
    // ############################################################
    private LinkedList<int[]>                   Calc_SpecificRangeIDs;      // LinkedList of Ids that fall within a specific range
    private LinkedList<PreferenceTime>          Calc_SpecificRangeSet;      // LinkedList of Specific ranges Ids can be scheduled in


    private LinkedList<DataCompleteSchedule>    Calc_FullScheduleList;      // LinkedList of viableschedules and the people who can be in them.
    // TODO: may remove later
    private PreferenceTime                      Calc_ViableSchedule;        // Used to set viable time intervals in the ScheduleList LinkedList.

    private LinkedList<String>                  finalIDList = new LinkedList<>();
    private boolean                             Calc_IdealSchedule = false; // denotes if a time interval in ScheduleList contians everyone the user wants scheduled;
    // ############################################################

    // File data info and management
    // ############################################################
    private ManageJsonFile                      JsonFileManager = new ManageJsonFile(ManageFilePaths.GetLock_JSN_DataCard());
    private LinkedList<PreferenceFull>          FileData_Employee_FullList;
    private HashMap<Integer, PreferenceFull>    FullListKeyValuePair;
    // ############################################################

    // Default Values
    // ############################################################
    private DataIDandDays       IDWeekdayPair_IDENTSort;
    private DataIDandDays       IDWeekdayPair_DAYSort;
    private int[]               IDList_AppliedIDAndDayPref;
    private PreferenceFull[]    Employee_FullList_Array;
    private PreferenceFull[]    Employee_FullList_RefinedArray;
    private final String[]      WEEK_DEFAULT;
    private final int           WEEK_LENGTH;
    // ############################################################
    


    /**
     * Constructor
     */
    public ManageScheduleCalculation() {

        this.WEEK_LENGTH  = SystemInfoManager.GET_SYSTEM_VALUE_INT(global.BASICVALUESINT.INT, 0);
        this.WEEK_DEFAULT = SystemInfoManager.GET_SYSTEM_VALUE_WEEK(global.WEEKTYPE.SHORT);
        
        this.UserInput_WeekDays = new InputWeek();
        this.UserInput_WeekDays.SetAll();

        this.Calc_FullScheduleList = new LinkedList<>();
        
        try {
            Paramater_Init_FullList();
        } catch (IOException e) {
            // TODO: error message
        }

    } // ManageScheduleCalculation()


    // INITIALIZATION
    // ############################################################
    /**
     * Paramater_Init_FullList
     * Description: Initializes the full possible list of people from the relvant Json file.
     * @throws StreamReadException
     * @throws DatabindException
     * @throws IOException
     */
    private void Paramater_Init_FullList() throws StreamReadException, DatabindException, IOException {
        
        this.FileData_Employee_FullList = JsonFileManager.readJson_FullPref();
        this.Employee_FullList_Array = FileData_Employee_FullList.toArray(new PreferenceFull[0]);

        FullListKeyValuePair = new HashMap<>();

        for (PreferenceFull Preference : Employee_FullList_Array) {
            FullListKeyValuePair.put(Preference.GetIdent(), Preference);
        }

        System.out.println("hashMap size: " + FullListKeyValuePair.size());
    } // Paramater_Init_FullList()
    // ############################################################





    // PREFERECE RESET
    // ############################################################
    public void ResetALLPreferences() {
        ResetPreference_People();
        ResetPreference_Weekdays();
        ResetPreference_Times();
    } // ResetALLPreferences

    public void ResetPreference_People() {
        this.UserInput_PeopleList   = new int[0];
        this.UserPref_IDsProvided   = false;
    } // ResetPreference_People()

    public void ResetPreference_Weekdays() {
        this.UserInput_WeekDays.SetAll();
        this.userPref_SpecificDays  = false;
    } // ResetPreference_Weekdays()

    public void ResetPreference_Times() {
        this.UserInput_UserTimes    = new PreferenceTime[0];
        this.UserPref_SpecificTimes = false;
    } // ResetPreference_Times
    // ############################################################





    // PREFERENCE SET
    // ############################################################
    public void SetPreference_People(int[] INPUT_IDENT) {
        this.UserInput_PeopleList   = INPUT_IDENT.clone();
        this.UserPref_IDsProvided   = true;
        System.out.println("People size: " + UserInput_PeopleList.length);
    }

    public void SetPreference_Weekdays(String[] INPUT_WEEKDAYS) {
        this.UserInput_WeekDays.CopyAll(INPUT_WEEKDAYS);
        this.userPref_SpecificDays  = true;
    } 

    public void SetPreference_Times(LinkedList<PreferenceTime> INPUT_TIME) {
        this.UserInput_UserTimes    = INPUT_TIME.toArray(new PreferenceTime[0]);
        this.UserPref_SpecificTimes = true;
    } // SetPreference_Times()
    // ############################################################



    // clear calculated schedule
    // ############################################################
    public void ClearCalculations() {
        this.Calc_FullScheduleList.clear();
    }
    // ############################################################



    /**
     * RetrieveSchedule()
     * Description: public method called in order to pass ScheduleList outside the class
     */
    public LinkedList<DataCompleteSchedule> RetrieveSchedule() {

        // Preference Specification set
        // ############################################################
        Paramater_ApplyPref_IDENT();
        Paramater_ApplyPref_WeekDays();
        // ############################################################


        // Preference Employee Set
        // ############################################################
        // Employee_FullList_RefinedArray is the array used in creating the schedules it is populated with the ids of people 
        // who met the previous specifications (besides the atual times)
        this.Employee_FullList_RefinedArray = new PreferenceFull[IDList_AppliedIDAndDayPref.length];

        for (int Position_RefinedList = 0; Position_RefinedList < IDList_AppliedIDAndDayPref.length; Position_RefinedList++) {

            for (int Position_fullList = 0; Position_fullList < Employee_FullList_Array.length; Position_fullList++) {

                if (IDList_AppliedIDAndDayPref[Position_RefinedList] == Employee_FullList_Array[Position_fullList].GetIdent()) {
                    System.out.println("ID added:" + Employee_FullList_Array[Position_fullList].GetIdent());
                    this.Employee_FullList_RefinedArray[Position_RefinedList] = new PreferenceFull(Employee_FullList_Array[Position_fullList]);
                }

            } // for (int Position_fullList = 0; Position_fullList < Employee_FullList_Array.length; Position_fullList++)

        } // for (int Position_RefinedList = 0; Position_RefinedList < IDList_AppliedIDAndDayPref.length; Position_RefinedList++)
        // ############################################################

        // used in Calculate_ScheduleList() and CalculateSpecificRange()
        Calc_SpecificRangeIDs = new LinkedList<>(); // holds int[] arrays of ids for a given time range
        Calc_SpecificRangeSet = new LinkedList<>(); // holds a given time range for the same position relative to the int[] in Calc_SpecificRangeIDs

        // General Schedule Calculation
        // ############################################################
        Calculate_ScheduleList();
        // ############################################################


        // Specific Range schedule calculation
        // ############################################################
        CalculateSpecificRange();
        // ############################################################
        
        return Calc_FullScheduleList;

    } // RetrieveSchedule()










    /**
     * Paramater_ApplyPref_IDENT
     * Description: Based off of the currently set ID preference, this method applies them to the total list of people, removing people from the list who 
     * the user doesn't want scheduled.
     */
    private void Paramater_ApplyPref_IDENT() {

        // IF - the user has provided a specific list of IDs they want scheduled
        if (UserPref_IDsProvided == true) {

            // Stores a key value data pairs in the form of user IDs and the String[] of weekdays they can be scheduled on
            this.IDWeekdayPair_IDENTSort = new DataIDandDays(UserInput_PeopleList.length);

            int CurrentValue_IdentPref = 0;
            int Currentvalue_IdentList = 0;

            // iterate throught he full list of ids the user has selected
            for (int Position_IdentList = 0; Position_IdentList < UserInput_PeopleList.length; Position_IdentList++) {

                // for each id the user selected iterate over the full list of preferences in Employee_FullList_Array[]
                for (int Position_FullList = 0; Position_FullList < Employee_FullList_Array.length; Position_FullList++) {

                    // current ID in the user submitted array
                    CurrentValue_IdentPref = UserInput_PeopleList[Position_IdentList];
                    // current ID in the complete preference array
                    Currentvalue_IdentList = Employee_FullList_Array[Position_FullList].GetIdent();

                    // if these values are the same add the Id and the days associated with that persons preference to the IDWeekdayPair_IDENTSort object
                    // which acts as a key value pair storage
                    if (CurrentValue_IdentPref == Currentvalue_IdentList) {
                        this.IDWeekdayPair_IDENTSort.Set_Values(Position_IdentList, CurrentValue_IdentPref, Employee_FullList_Array[Position_FullList].GetDays());
                        break;
                    }

                } // for (int Position_FullList = 0; Position_FullList < FileData_Employee_FullList.size(); Position_FullList++)

            } // for (int Position_IdentList = 0; Position_IdentList < UserInput_PeopleList.length; Position_IdentList++)
        

        // ELSE - the user has not provided a list of IDs they want scheduled, get key value pairs from the total list of people
        } else {

            // Stores a key value data pairs in the form of user IDs and the String[] of weekdays they can be scheduled on
            this.IDWeekdayPair_IDENTSort = new DataIDandDays(FileData_Employee_FullList.size());

            int CurrentValue_ID = 0;

            // iterate through all preferences in the full preference list
            for (int Position_FullListAll = 0; Position_FullListAll < Employee_FullList_Array.length; Position_FullListAll++) {

                // add the ids and their preferred days to the IDWeekdayPair_IDENTSort object
                CurrentValue_ID = Employee_FullList_Array[Position_FullListAll].GetIdent();
                this.IDWeekdayPair_IDENTSort.Set_Values(Position_FullListAll, CurrentValue_ID, Employee_FullList_Array[Position_FullListAll].GetDays());

            } // for (int Position_FullListAll = 0; Position_FullListAll < FileData_Employee_FullList.size(); Position_FullListAll++)


        }
        
    } // Paramater_ApplyPref_IDENT()










    private void Paramater_ApplyPref_WeekDays() {


        // Ensures the key value pair is initialized and contains some values
        if (this.IDWeekdayPair_IDENTSort == null) {
            Paramater_ApplyPref_IDENT();
        }


        // the user has specific days they want scheduled
        if (userPref_SpecificDays == false) {

            // the days the user wants scheduled
            String[]    UserWeekDays    = this.UserInput_WeekDays.GetWeekArray();
            // the list of ids that can be scheduled on these days
            int[]       IDList          = this.IDWeekdayPair_IDENTSort.GetArraySetIDs();
            // ID weekday pair
            String[][]  PREF_Weekdays   = this.IDWeekdayPair_IDENTSort.GetArraySetWeekDays();
            // size of the key value list
            int         Size_IDWeekday  = this.IDWeekdayPair_IDENTSort.GetArraySetLength();
            // size of the sorted day list
            int         DaySort_constructionSize = 0;
            // holds the current day
            String      DayReturned;


            // ############################################################
            // IDWeekdayPair_DAYSort stores the days that can be scheduled on based on the preferences of each person and the submitted days of the user
            // in essence it finds the days that can be scheduled on and reduces them based on what days the user allows the system to be scheduled on
            // i.e if mon, wed and fri, are all days the selected ID list can be scheduled on and the user only selects wednesday the list gets reduced to just wed
            // ############################################################
            
            // Nested for loop to get the correct size for IDWeekdayPair_DAYSort the object that stores the final list of ids and days that can be scheduled
            // ############################################################
            // Iterates over the full key value pair
            // iterates through the positions of IDs stored in the pair
            for (int Position_IDWeekday = 0; Position_IDWeekday < Size_IDWeekday; Position_IDWeekday++) {

                // iterates over each day in the current key value ID weekdays pair
                for (int Position_Day = 0; Position_Day < this.WEEK_LENGTH; Position_Day++) {

                    // get the day stored in PREF_Weekdays correlating to the currently iterated ID
                    DayReturned = PREF_Weekdays[Position_IDWeekday][Position_Day];

                    // ensures the value exists
                    if (DayReturned != null) {
                        // if the day a user can be scheduled on is one that the user wants to schedule a meeting on, increment the construction size and break
                        if (DayReturned.equals(UserWeekDays[Position_Day])) {
                            DaySort_constructionSize++;
                            break;
                        }
                    } // if (DayReturned != null)

                } // for (int Position_Day = 0; Position_Day < this.WEEK_LENGTH; Position_Day++)

            } // for (int Position_IDWeekday = 0; Position_IDWeekday < Size_IDWeekday; Position_IDWeekday++)
            // ############################################################



            // CREATE IDWeekdayPair_DAYSort of size DaySort_constructionSize based on the previous for loops
            // ############################################################
            this.IDWeekdayPair_DAYSort = new DataIDandDays(DaySort_constructionSize);
            // ############################################################



            // Populate IDWeekdayPair_DAYSort with ids and days that the user wants scheduled. this will be the list used in schedule calculations
            // ############################################################
            for (int Position_IDWeekday = 0; Position_IDWeekday < Size_IDWeekday; Position_IDWeekday++) {
                
                // iterates over each day in the current key value ID weekdays pair
                for (int Position_Day = 0; Position_Day < this.WEEK_LENGTH; Position_Day++) {
                    
                    // if the day match at least once
                    DayReturned = PREF_Weekdays[Position_IDWeekday][Position_Day];

                    if (DayReturned != null) {
                        if (DayReturned.equals(UserWeekDays[Position_Day])) {

                            this.IDWeekdayPair_DAYSort.Set_Values(Position_IDWeekday, IDList[Position_IDWeekday], PREF_Weekdays[Position_IDWeekday]);
                            break;

                        } // if (DayReturned.equals(UserWeekDays[Position_Day]))

                    } // if (DayReturned != null)

                } // for (int Position_Day = 0; Position_Day < this.WEEK_LENGTH; Position_Day++)

            } // for (int Position_IDWeekday = 0; Position_IDWeekday < Size_IDWeekday; Position_IDWeekday++)
            // ############################################################


            // Set IDList_AppliedIDAndDayPref to a sorted List
            // ############################################################
            this.IDList_AppliedIDAndDayPref = IDWeekdayPair_DAYSort.GetArraySetIDs();
            // ############################################################

        } else {
            // the user has not specified any days
            // Set IDList_AppliedIDAndDayPref to the unsorted default list of available ids based on user specifications
            // ############################################################
            this.IDList_AppliedIDAndDayPref = IDWeekdayPair_IDENTSort.GetArraySetIDs();
            // ############################################################

        }

    } // Paramater_ApplyPref_WeekDays()









    /**
     * Calculate_ScheduleList()
     * Description: Calculates schedule using parameters calculated in Paramater_ApplyPref_IDENT() and Paramater_ApplyPref_WeekDays();
     */
    private void Calculate_ScheduleList() {

        // calculation variables
        // ############################################################
        String[]    WeekDay_Iteration;  // WeekDays that should be iterated over
        String      DAY_Current;        // Current Day being iterated over from WeekDay_Iteration
        // ############################################################


        // ensures a valid weekday list exists in any scenario
        // ############################################################
        if (userPref_SpecificDays == true) {
            // use the user input week day list
            WeekDay_Iteration = UserInput_WeekDays.GetWeekArray();
        } else {
            // use every day of the week
            WeekDay_Iteration = this.WEEK_DEFAULT.clone();
        }
        // ############################################################


        // Iterate over each day the user selected, at least one at most every day of the week
        // ############################################################
        for (int Pos = 0; Pos < WEEK_DEFAULT.length; Pos++) {

            if (WeekDay_Iteration[Pos] != null) {

                DAY_Current = WeekDay_Iteration[Pos];
                
                /**
                 * for each day iterate through every user selected time interval they want to make a schedule for.
                 * If they did not submit any preferences create a schedule for the full hours of the day
                 */
                // interval of user submitted time(s)
                // ############################################################
                int Interval_HourStart  = 0;
                int Interval_MinStart   = 0;
                int Interval_HourEnd    = 23;
                int Interval_MinEnd     = 59;
                // ############################################################


                /**
                 * Calculating times
                 * This section calculates which people can meet in the selected time interval(s) for that day
                 */
                if (UserPref_SpecificTimes == false) {              // user did not submit any times

                    // iterate over each person with these default values
                    // calculates schedule
                    // CalculatePerInterval(Interval_HourStart, Interval_MinStart, Interval_HourEnd, Interval_MinEnd, MaxSize, DAY_Current);
                    CalculateGeneralInterval(Interval_HourStart, Interval_MinStart, Interval_HourEnd, Interval_MinEnd, DAY_Current);
                    
                } else if (UserPref_SpecificTimes == true) {        // User did submit times

                    // For each itnerval the user entered
                    for (PreferenceTime TimeInterval_UserInput : UserInput_UserTimes) {

                        // user input time intervals
                        Interval_HourStart  = TimeInterval_UserInput.GetStartTimeHour();
                        Interval_MinStart   = TimeInterval_UserInput.GetStartTimeMin();
                        Interval_HourEnd    = TimeInterval_UserInput.GetEndTimeHour();
                        Interval_MinEnd     = TimeInterval_UserInput.GetEndTimeMin();
                        
                        // calculates schedule
                        // CalculatePerInterval(Interval_HourStart, Interval_MinStart, Interval_HourEnd, Interval_MinEnd, MaxSize, DAY_Current);
                        CalculateGeneralInterval(Interval_HourStart, Interval_MinStart, Interval_HourEnd, Interval_MinEnd, DAY_Current);

                    } // for (PROG_DAL_A_TimeInput TimeInputInterval : UserInput_UserTimes)
                    
                } // else if (UserPref_SpecificTimes == true)

            } // if (WeekDay_Iteration[Pos] != null)
            
        } // for (String Day : WeekDays)

    } // Calculate_ScheduleList()





    /**
     * CalculateInterval()
     * Description: runs calculations for the full list of people provided one at a time
     * segmeneted like this to remove duplicate code
     */
    private void CalculateGeneralInterval(int STARTHOUR, int STARTMIN, int ENDHOUR, int ENDMIN, String PREFDAY) {

        // Calculation variables
        // ############################################################

        // user submitted preference day and time
        int     IntervalStartHour   = STARTHOUR;
        int     IntervalStartMin    = STARTMIN;
        int     IntervalEndHour     = ENDHOUR;
        int     IntervalEndMin      = ENDMIN;
        String  IntervalDay         = PREFDAY;

        // prevalence and range indicators
        int[] HourPrevalence    = new int[24];      // each position marks how many people can meet in that specific hour
        int[] MinStartRange     = new int[24];      // each position marks the latest start minute time for that specific hour
        int[] MinEndRange       = new int[24];      // each position marks the earliest end time for that specific hour

        // ensures arrays are initialized with correct values
        Arrays.fill(HourPrevalence, 0);
        Arrays.fill(MinStartRange, 0);
        Arrays.fill(MinEndRange, 60);

        // preference variables to store an interval in a selected datacard
        // these values store exisiting employee preference daya to be compared against user selected intervals (above)
        int     PreferenceStartHour;
        int     PreferenceStartMin;
        int     PreferenceEndHour;
        int     PreferenceEndMin; 
        
        // 2D array storing hour and all employees who fall on that Hour
        //TODO: Change
        Object[][] EmployeeHourRelation = new Object[24][1];

        for (int Pos = 0; Pos < EmployeeHourRelation.length; Pos++) {
            // initialize an array to hold the IDs
            EmployeeHourRelation[Pos][0] = new int[Employee_FullList_RefinedArray.length];
            // set all values to -1, values of -1 will be filtered out later
            Arrays.fill(((int[]) EmployeeHourRelation[Pos][0]), -1);
            //EmployeeHourRelation[Pos][0] = new LinkedList<Integer>();





        }
        // ############################################################


        // While loop variables
        // ############################################################
        int             IntervalPos;    // current time preference interval in an emplyee preference object
        PreferenceFull  Employee;       // current employee preference object being compared
        // ############################################################


        // Iterate through every Preference datacard in the refined Array previously calculated
        // ############################################################
        for (int IDPosition = 0; IDPosition < Employee_FullList_RefinedArray.length; IDPosition++) {
            
            // Set employee preferenc eobject from the full refined list of them
            Employee    = Employee_FullList_RefinedArray[IDPosition];
            // Set IntervalPos to 0 for each while loop iteration
            IntervalPos = 0;    

            // iterate through every interval in each Preference 
            while (IntervalPos < Employee.GetIntervals().length) {
                
                // if the interval lies on the correct day retrieve and mark its times in the Hour Prevalence int[]
                if (Employee.GetIntervals()[IntervalPos].GetWeekDay().equals(IntervalDay)) {

                    PreferenceStartHour = Employee.GetIntervals()[IntervalPos].GetStartTimeHour();
                    PreferenceStartMin  = Employee.GetIntervals()[IntervalPos].GetStartTimeMin(); 
                    PreferenceEndHour   = Employee.GetIntervals()[IntervalPos].GetEndTimeHour();  
                    PreferenceEndMin    = Employee.GetIntervals()[IntervalPos].GetEndTimeMin();

                    for (int Pos = PreferenceStartHour; Pos < PreferenceEndHour; Pos++) {
                        HourPrevalence[Pos]++;
                    }

                    if (MinStartRange[PreferenceStartHour] < PreferenceStartMin) {
                        MinStartRange[PreferenceStartHour] = PreferenceStartMin;
                    }

                    if (MinEndRange[PreferenceEndHour] > PreferenceEndMin) {
                        MinEndRange[PreferenceEndHour] = PreferenceEndMin;
                    }

                    // access the 2d array [Hour][int[] for IDs for the hour]
                    for (int hour = PreferenceStartHour; hour <= PreferenceEndHour; hour++) {
                        // at row (hour of the day) in the only column (id list int[]) set the id at the current position (EmployeePosition)
                        // in Employee_FullList_RefinedArray.
                        ((int[]) EmployeeHourRelation[hour][0])[IDPosition] = Employee.GetIdent();
                    }

                } // (Employee.GetIntervals()[IntervalPos].GetWeekDay().equals(IntervalDay))

                // increment preference interval each while loop
                IntervalPos++;

            } // while (IntervalPos < Employee.GetIntervals().length)

        } // for (PreferenceFull Employee: Employee_FullList_RefinedArray)
        // ############################################################



        // Refine the data based on user Input
        // remove any values that fall outside user time input
        // ############################################################
        // remove all prevalence data for values that fall before the hour start time
        for (int Pos = 0; Pos < IntervalStartHour; Pos++) {
            HourPrevalence[Pos] = 0;
        }
        // remove all prevalence data for values that fall after the hour end itme
        for (int Pos = IntervalEndHour; Pos < HourPrevalence.length; Pos++) {
            HourPrevalence[Pos] = 0;
        }

        // Ensure that the minute range for the selected hours take precedence over any user preference if it falls outside the range
        if (MinStartRange[IntervalStartHour] < IntervalStartMin) {
            MinStartRange[IntervalStartHour] = IntervalStartMin;
        }

        // Ensure that the minute range for the selected hours take precedence over any user preference if it falls outside the range
        if (MinEndRange[IntervalEndHour] > IntervalEndMin) {
            MinEndRange[IntervalEndHour] = IntervalEndMin;
        }
        // ############################################################



        // schedule intervals
        int hourStartTime   = 0;    // Starting hour for the schedule
        int hourEndingTime  = 0;    // ending hour for the schedule

        // current id set in a given hour
        int[] CurrentIDs;
        // id set in a subsequent hour
        int[] NextIDs;
        // Id list filtered of any -1s from EmployeeHourRelation[][]
        int[] FilteredIdList;

        int[] temp;
        System.out.println("Day: " + PREFDAY);
        for (int x = 0; x < 24; x++) {
            temp = (int[]) EmployeeHourRelation[x][0];

            (EmployeeHourRelation[x][0]) = Arrays.stream(temp).filter(num -> num >= 0).toArray();

            System.out.println("Full ID Set: " + Arrays.toString((int[]) EmployeeHourRelation[x][0]));
        }


        // Adjusting Schedules
        // ############################################################
        // the for loop iterates over each hour of the day.
        // each loop it will check the current id set for that hour and
        // then in the while loop, it will continue to iterat over the subsequent
        // hours setting NextIds to that id set while CurrentIds remain the same.
        // the while loop will continue until the sets contain different ids
        // when this happens, a schedule will be created with that id set.
        // ############################################################

        // loop through every hour in the pinterval
        for (int hourPos = IntervalStartHour; hourPos < IntervalEndHour; hourPos++) {
            // only check ids if there is at least a single available person to be scheduled
            if (HourPrevalence[hourPos] > 0) {
                

                // CurrentIDs - beginning set of ids to be compared against
                // NextIDs - contious new set of ids to compare
                // ############################################################
                // get the current ids available to be scheduled at a given hour
                CurrentIDs = (int[]) EmployeeHourRelation[hourPos][0];
                Arrays.sort(CurrentIDs);

                // get the current ids available to be scheduled at a given hour to be compared to CurrentIDs
                NextIDs = (int[]) EmployeeHourRelation[hourPos][0];
                Arrays.sort(NextIDs);
                // ############################################################

                // For each loop, only
                //if (Arrays.equals(CurrentIDs, NextIDs)) {

                // both default to the current hourPos each time a new set of ids is compared
                // ############################################################
                hourStartTime   = hourPos; // hourStartTime - starting hour interval
                hourEndingTime  = hourPos; // hourEndingTime - ending hour interval
                // ############################################################


                System.out.println("Hour start " + hourStartTime);

                // while the arrays of CurrentIDs/NextIDs are the same increment the hour
                // ############################################################
                while ( (Arrays.equals(CurrentIDs, NextIDs)) && (hourEndingTime < IntervalEndHour) && (HourPrevalence[hourPos] > 0)) {
                    // get the current ids available to be scheduled at a given hour to be compared to CurrentIDs
                    NextIDs = (int[]) EmployeeHourRelation[hourEndingTime][0];
                    Arrays.sort(NextIDs);
                    hourEndingTime++;
                    System.out.println("Hour increment " + hourEndingTime);
                }
                // ############################################################


                // because NextIDs is set before incrmenting hourEndingTime, hourEndingTime is incremented twice before the while loop ends
                hourEndingTime = hourEndingTime - 2;
                System.out.println("Hour end " + hourEndingTime);


                // ensure that the ending never comes before the start time
                if (hourEndingTime < hourStartTime ) {
                    hourEndingTime = hourStartTime;
                } 


                // add schedule only if the ucrrent list contains ids
                if (CurrentIDs.length > 0) {
                    // Create a schedule with this time frame
                    // CalculateSpecificRange(StartHour, MinStartRange[StartHour], EndHour, MinEndRange[EndHour], IntervalDay);
                    FilteredIdList = Arrays.stream(CurrentIDs).filter(num -> num >= 0).toArray();

                    System.out.println("filtered list---");
                    for (int x = 0; x < FilteredIdList.length; x++) {
                        System.out.println("filtered list: " + FilteredIdList[x]);
                    }

                    System.out.println("Added to Calc_SpecificRangeIDs");
                    System.out.println("Day: " + IntervalDay);
                    System.out.println("Start hour: " + hourStartTime);
                    System.out.println("End Hour: " + hourEndingTime);

                    // minute end range is a valid time input
                    if (MinEndRange[hourEndingTime] < 60) {
                        Calc_SpecificRangeIDs.add(FilteredIdList);
                        Calc_SpecificRangeSet.add(new PreferenceTime(IntervalDay, hourStartTime, MinStartRange[hourStartTime], hourEndingTime, MinEndRange[hourEndingTime]));
                    // minute range has not been altered increment ending hour and set end minute time to 0
                    // i.e 4:60pm becomes 5:00pm
                    } else {
                        Calc_SpecificRangeIDs.add(FilteredIdList);
                        Calc_SpecificRangeSet.add(new PreferenceTime(IntervalDay, hourStartTime, MinStartRange[hourStartTime], hourEndingTime + 1, 0));
                    }

                } // if (CurrentIDs.length > 0)

                // update hourPos to the current ending position for the next loop
                hourPos = hourEndingTime;

                //} // if (Arrays.equals(CurrentIDs, NextIDs))

            } // if (HourPrevalence[hourPos] > 0) 

        } // for (int hourPos = IntervalStartHour; hourPos < IntervalEndHour; hourPos++)

        System.out.println("Minute");
        for (int x = 0; x < 24; x++) {
            System.out.println("Min: " + MinEndRange[x]);
        }

    } // CalculateInterval()





    // Calculate Schedule Specific range
    // private void CalculateSpecificRange(int STARTHOUR, int STARTMIN, int ENDHOUR, int ENDMIN, String PREFDAY) {
    private void CalculateSpecificRange() {
        

        // Linked list Set
        // Calc_SpecificRangeIDs    - in each position carries a set of ides that an be scheduled
        // Calc_SpecificRangeSet    - carries a preference time for the Id array at the same relative position in Calc_SpecificRangeIDs
        // ############################################################
        int LinkedListSize = 0;

        if (Calc_SpecificRangeIDs.size() == Calc_SpecificRangeSet.size()) {
            LinkedListSize = Calc_SpecificRangeIDs.size();
            System.out.println("Set Size: " + LinkedListSize);
        } else {
            //TODO: change to global message
            // error
            System.out.println("different id set size");
        }
        // ############################################################


        // calculation variables
        // ############################################################
        int[]           CurrentIdList;      // Id list stored in Calc_SpecificRangeIDs at a given position
        int[]           nextIdList;         // Id List at the next interval if it exists
        PreferenceTime  CurrentTimeSet;     // current preference for a given id set
        PreferenceFull  CurrentPreference;  // current preference for a given id in FilteredIdList
        // ############################################################



        // iterate over each set of ids paired with with their respective refined schedules
        for (int DuelPosition = 0; DuelPosition < LinkedListSize; DuelPosition++) {
            
            // Calculation variables
            // ############################################################
            // Id list and preferences
            CurrentIdList       = Calc_SpecificRangeIDs.get(DuelPosition);
            CurrentTimeSet      = Calc_SpecificRangeSet.get(DuelPosition);
            // User submitted preference day and time
            // Used to compare -> do not alter
            int     IntervalStartHour   = CurrentTimeSet.GetStartTimeHour();
            int     IntervalStartMin    = CurrentTimeSet.GetStartTimeMin();
            int     IntervalEndHour     = CurrentTimeSet.GetEndTimeHour();
            int     IntervalEndMin      = CurrentTimeSet.GetEndTimeMin();
            String  IntervalDay         = CurrentTimeSet.GetWeekDay();
            // preference variables to store an interval in a selected datacard
            // Stores employee preferece, update each iteration to new preference for comaprison
            int     EmpPrefStartHour    = 0;
            int     EmpPrefStartMin     = 0;
            int     EmpPrefEndHour      = 23;
            int     EmpPrefEndMin       = 59;
            String  EmpPrefDay;         // TODO: possibly change to a default value
            // latest and earliest start times throughout all intervals in this time preference
            int earliestStartTimeHour   = 23;   // Earliest hour a person CAN be scheduled on
            int earliestStartTimeMin    = 59;   // minute for the earliest hour that a person CAN be scheduled on
            int earliestEndTimeHour     = 23;   // Earliest hour a person CAN'T be scheduled on
            int earliestEndTimeMin      = 59;   // minute for the earliest hour a person CAN'T be scheduled on
            // latest and earliest end times throughout all intervals in this time preference
            int latestStartTimeHour     = 0;    // latest hour a person CAN be scheduled on
            int latestStartTimeMin      = 0;    // minute for the latest hour a person CAN be scheduled on
            int latestEndTimeHour       = 0;    // latest Hour a person CAN'T be scheduled on
            int latestEndTimeMin        = 0;    // minute for the latest Hour a Person CANN'T be scheduled on
            // ############################################################


            // only modify schedule times if there is more than one person in the list
            if (CurrentIdList.length > 1) {

                System.out.println("ID list --");
                for (int x = 0; x < CurrentIdList.length; x++) {
                    System.out.println("List of ID: " + CurrentIdList[x]);
                }




                // Iterate through each person in th Id list
                for (int IdPos = 0; IdPos < CurrentIdList.length; IdPos++) {

                    CurrentPreference = FullListKeyValuePair.get(CurrentIdList[IdPos]);

                    // ensure the object isn't null
                    if (CurrentPreference != null) {

                        // Iterate through each interval a person in the ID list (CurrentIdList) has.
                        for (int interval = 0; interval < CurrentPreference.GetIntervals().length; interval++) {

                            // preference for each employee within this interval
                            EmpPrefStartHour    = CurrentPreference.GetIntervals()[interval].GetStartTimeHour();
                            EmpPrefStartMin     = CurrentPreference.GetIntervals()[interval].GetStartTimeMin();
                            EmpPrefEndHour      = CurrentPreference.GetIntervals()[interval].GetEndTimeHour();
                            EmpPrefEndMin       = CurrentPreference.GetIntervals()[interval].GetEndTimeMin();
                            EmpPrefDay          = CurrentPreference.GetIntervals()[interval].GetWeekDay();
                            
                            // ensure the interval lies on the correct day
                            if (EmpPrefDay.equals(IntervalDay)) {

                                // Checks earliest start time a user can be scheduled
                                // moves the time back if a new employee preference comes before it
                                // ############################################################
                                // preference comes after or on the user selected interval
                                // preference comes on or before a previously held earliest start time
                                if ( (EmpPrefStartHour >= IntervalStartHour) && (EmpPrefStartHour <= earliestStartTimeHour) ) {
                                    
                                    // employee preference is the same hour as the previously held earleist start time, hour remains the same
                                    // employee preference minute comes before the previously held earliest minute for this hour
                                    if ( (EmpPrefStartHour == earliestStartTimeHour) && (EmpPrefStartMin < earliestStartTimeMin) ) {
                                        earliestStartTimeMin = EmpPrefStartMin;
                                    }

                                    // employee preference comes before the previously held earliest start time, change both the hour and minute to reflect this
                                    if (EmpPrefStartHour < earliestStartTimeHour) {
                                        earliestStartTimeHour   = EmpPrefStartHour;
                                        earliestStartTimeMin    = EmpPrefStartMin;
                                    }

                                } // ( (EmpPrefStartHour >= IntervalStartHour) && (EmpPrefStartHour <= earliestStartTimeHour) )
                                // ############################################################



                                // checks earliest end time a user can be scheduled
                                // moves the time back if a new employee preference comes before it
                                // ############################################################
                                // preference comes after or on the end interval and before or on the current earliest end time
                                if ( (EmpPrefEndHour <= IntervalEndHour) && (EmpPrefEndHour <= earliestEndTimeHour) ) {
                                    
                                    // employee preference is the same hour as the previously held earleist end time, hour remains the same
                                    // employee preference minute comes before the previously held end minute for this hour, update it
                                    if ( (EmpPrefEndHour == earliestEndTimeHour) && (EmpPrefEndMin < earliestEndTimeMin) ){
                                        earliestEndTimeMin = EmpPrefEndMin;
                                    }

                                    // employee preference comes before the previously held earliest end time, change both the hour and minute to reflect this
                                    if (EmpPrefEndHour < earliestEndTimeHour) {
                                        earliestEndTimeHour = EmpPrefEndHour;
                                        earliestEndTimeMin  = EmpPrefEndMin;
                                    }

                                } // if ( (EmpPrefEndHour <= IntervalEndHour) && (EmpPrefEndHour <= earliestEndTimeHour) ) {
                                // ############################################################



                                // Checks latest Start time an employee can be scheduled
                                // move the time forward if a new preference comes after it.
                                // ############################################################
                                // if the preference time comes on or after the interval and on or after the current latest start time
                                if ( (EmpPrefStartHour >= IntervalStartHour) && (EmpPrefStartHour >= latestStartTimeHour) ) {
                                    
                                    // preference lies on the same hour interval but the minute is later, update the minute only
                                    if ( (EmpPrefStartHour == latestStartTimeHour) && (EmpPrefStartMin > latestStartTimeMin) ){
                                        latestStartTimeMin = EmpPrefStartMin;
                                    }

                                    // preference lies after the current latest hour, update both hour and minute to the new latest time
                                    if (EmpPrefStartHour > latestStartTimeHour) {
                                        latestStartTimeHour = EmpPrefStartHour;
                                        latestStartTimeMin  = EmpPrefStartMin;
                                    }

                                } // if ( (EmpPrefStartHour >= IntervalStartHour) && (EmpPrefStartHour >= latestStartTimeHour) )
                                // ############################################################



                                // checks latest end time an employee can be scheduled
                                // moves the time forward if a new preference comes after it
                                // ############################################################
                                // preference time comes on or after the end interval and on or after the latest end time
                                if ( (EmpPrefEndHour <= IntervalEndHour) && (EmpPrefEndHour >= latestEndTimeHour) ) {
                                    
                                    // preference hour lies on the same interval, employee minute comes later, update the minute only
                                    if ( (EmpPrefEndHour == latestEndTimeHour) && (EmpPrefEndMin > latestEndTimeMin) ){
                                        latestEndTimeMin = EmpPrefEndMin;
                                    }

                                    // if the preference hour comes after the current latest hour change both hour and minute to the new latest times
                                    if (EmpPrefEndHour > latestEndTimeHour) {
                                        latestEndTimeHour = EmpPrefEndHour;
                                        latestEndTimeMin = EmpPrefEndMin;
                                    }

                                } // if ( (EmpPrefEndHour <= IntervalEndHour) && (EmpPrefEndHour >= latestEndTimeHour) ) {
                                // ############################################################

                            } // (EmpPrefDay.equals(IntervalDay)) {

                        } // for (int interval = 0; interval < CurrentPreference.GetIntervals().length; interval++)

                    } // if (!CurrentPreference.equals(null)) {

                } // for (int IdPos = 0; IdPos < CurrentIdList.length; IdPos++) {





                //CHECKs
                System.out.println("earliestStartTimeHour:" + earliestStartTimeHour);
                System.out.println("earliestStartTimeMin :" + earliestStartTimeMin);
                System.out.println("earliestEndTimeHour  :" + earliestEndTimeHour);
                System.out.println("earliestEndTimeMin   :" + earliestEndTimeMin);

                System.out.println("latestStartTimeHour  :" + latestStartTimeHour);
                System.out.println("latestStartTimeMin   :" + latestStartTimeMin);
                System.out.println("latestEndTimeHour    :" + latestEndTimeHour);
                System.out.println("latestEndTimeMin     :" + latestEndTimeMin);



                // Check if any intervals do not overlap
                // ############################################################
                // if the earliest end time comes before the latest start time, there is an interval where not all people can be scheduled
                // if this is true, then the schedule should condense to the latest end time and the earliest start time.
                // if this is false, then the schedule should condesne to the earliest end time and the latest start time

                // Situation TRUE   (at least two times don't overlap)
                // [--|++++++|-----------]  (time frame 1)
                // [------------|+++++|--]  (time frame 2)
                // 
                // [--|+++++++++++++++|--]  (Usedtime frame that gets everyone)     (Earliest start - latest end)

                // Situation FALSE  (all times overlap)
                // [--|++++++|-----------]  (time frame 1)
                // [-------|++++++++++|--]  (time frame 2)
                //
                // [-------|+|-----------]  (used time frame that gets everyone)    (latest start - earliest end)
                // ############################################################
                

                // Situation TRUE
                // earliest END hour is before the latest START hour
                if (earliestEndTimeHour < latestStartTimeHour) {
                    
                    System.out.println("A");
                    // condense schedule to earliest START time and latest END time to get everyone
                    // ############################################################
                    Calc_ViableSchedule = new PreferenceTime(IntervalDay, earliestStartTimeHour, earliestStartTimeMin, latestEndTimeHour, latestEndTimeMin);
                    // ############################################################

                // earliest end hour is the same as the latest starting hour
                } else if (earliestEndTimeHour == latestStartTimeHour) {
                    
                    // Situation TRUE
                    // ealiest END time minute comes on or before the latest START time minute
                    // an overlap does not occur at this location
                    if (earliestEndTimeMin <= latestStartTimeMin) {

                        System.out.println("B");
                        // condense schedule to earliest START time and latest END time to get everyone
                        // ############################################################
                        Calc_ViableSchedule = new PreferenceTime(IntervalDay, earliestStartTimeHour, earliestStartTimeMin, latestEndTimeHour, latestEndTimeMin);
                        // ############################################################


                    // earliest END time minute comes after the latest START time minute
                    // on overlap occurs here though small
                    // Situation FALSE
                    } else if (earliestEndTimeMin > latestStartTimeMin) {

                        System.out.println("C");
                        // condense to the latest START time and earliest END time hours hours with respective minutes
                        // Create A schedule preference time
                        // ############################################################
                        Calc_ViableSchedule = new PreferenceTime(IntervalDay, latestStartTimeHour, latestStartTimeMin, earliestEndTimeHour, earliestEndTimeMin);
                        // ############################################################
                    }

                // All times overlap
                // Situation FALSE
                } else if (earliestEndTimeHour > latestStartTimeHour) {

                    System.out.println("D");
                    // condense to the latest START time and earliest END time hours hours with respective minutes
                    // Create A schedule preference time
                    // ############################################################
                    Calc_ViableSchedule = new PreferenceTime(IntervalDay, latestStartTimeHour, latestStartTimeMin, earliestEndTimeHour, earliestEndTimeMin);
                    // ############################################################

                }


                if (UserPref_IDsProvided == true) {

                    // sort so both arrays are in the same order, necessary so Arrays.equals can check them both properly
                    // User selected IDs
                    Arrays.sort(UserInput_PeopleList);
                    // calculated schedule IDs
                    Arrays.sort(CurrentIdList);

                    if ( Arrays.equals(UserInput_PeopleList, CurrentIdList) ) {    // everyone the user wanted is on the list for this interval
                        Calc_IdealSchedule = true;
                    } else {                                                        // not everyone is on the list
                        Calc_IdealSchedule = false;
                    } // (UserInput_PeopleToSchedule.equals(Calc_AvailableIDs))

                } else {
                    // no users specified so no ideal schedule
                    Calc_IdealSchedule = false;
                } // (IDsProvided == true)


                // final id list used to create a schedule
                this.finalIDList.clear();

                for (int pos = 0; pos < CurrentIdList.length; pos++) {
                    finalIDList.add(String.valueOf(CurrentIdList[pos]));
                }



                // Full Schedule List
                // ############################################################
                Calc_FullScheduleList.add(new DataCompleteSchedule(IntervalDay, Calc_ViableSchedule, finalIDList, Calc_IdealSchedule));
                // ############################################################

            } else if (CurrentIdList.length == 1) {

                // check to see if the id exists in the next set
                // if it does, get the latest time available for it before it overlaps with another time
                int ID = CurrentIdList[0];





                // TODO: may rework
                if ((DuelPosition + 1) < Calc_SpecificRangeIDs.size()) {
                    
                    nextIdList = Calc_SpecificRangeIDs.get(DuelPosition);

                    for (int NextHourID: nextIdList) {
                        if (NextHourID == ID) {

                            Calc_SpecificRangeSet.get(DuelPosition + 1);
                            break;
                        }
                    } // for (int NextHourID: nextIdList)

                } // if ((DuelPosition + 1) < Calc_SpecificRangeIDs.size())



                if (UserPref_IDsProvided == true) {

                    // sort so both arrays are in the same order, necessary so Arrays.equals can check them both properly
                    // User selected IDs
                    Arrays.sort(UserInput_PeopleList);
                    // calculated schedule IDs
                    Arrays.sort(CurrentIdList);

                    if ( Arrays.equals(UserInput_PeopleList, CurrentIdList) ) {    // everyone the user wanted is on the list for this interval
                        Calc_IdealSchedule = true;
                    } else {                                                        // not everyone is on the list
                        Calc_IdealSchedule = false;
                    } // (UserInput_PeopleToSchedule.equals(Calc_AvailableIDs))

                } else {
                    // no users specified so no ideal schedule
                    Calc_IdealSchedule = false;
                } // (IDsProvided == true)



                // final id list used to create a schedule
                this.finalIDList.clear();

                this.finalIDList.add(String.valueOf(ID));
                
                // Create A schedule preference time
                // ############################################################
                Calc_ViableSchedule = new PreferenceTime(IntervalDay, IntervalStartHour, IntervalStartMin, IntervalEndHour, IntervalEndMin);
                // ############################################################

                // Full Schedule List
                // ############################################################
                Calc_FullScheduleList.add(new DataCompleteSchedule(IntervalDay, Calc_ViableSchedule, this.finalIDList, Calc_IdealSchedule));
                // ############################################################
            }

        } // for (int DuelPosition = 0; DuelPosition < LinkedListSize; DuelPosition++) {

    } //CalculateSpecificRange





} // PROG_BLL_SchedulingCalculation {}