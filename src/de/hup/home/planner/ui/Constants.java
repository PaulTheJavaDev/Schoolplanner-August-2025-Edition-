package de.hup.home.planner.ui;

import de.hup.home.enums.SchoolDays;

import java.awt.*;

public class Constants {

    public static final int FONT_SIZE = 20;
    public static final String FONT_NAME = "Arial";

    public static final String pattern = "dd/MM/yyyy";

    //Frame and Week-Container sizing
    public static final int FRAME_WIDTH = 1500;
    public static final int FRAME_HEIGHT = 800;

    public static final int LOGIN_FRAME_WIDTH = 1000;
    public static final int LOGIN_FRAME_HEIGHT = 1000;

    public static final int WEEK_CONTAINER_X = 150;
    public static final int WEEK_CONTAINER_Y = 100;
    public static final int WEEK_CONTAINER_WIDTH = 1200;
    public static final int WEEK_CONTAINER_HEIGHT = 400;

    //Blocks
    public static final int BREAK_BLOCK_WIDTH = 150;
    public static final int BREAK_BLOCK_HEIGHT = 25;

    //Day column layout
    public static final int DAY_COLUMN_WIDTH = 220;
    public static final int DAY_COLUMN_HEIGHT = WEEK_CONTAINER_HEIGHT - 200;
    public static final int WEEKDAYS_AMOUNT = SchoolDays.values().length;

    // -- Login Frame Stuff -- //

    public static final int REGISTER_FRAME_WIDTH = LOGIN_FRAME_WIDTH;
    public static final int REGISTER_FRAME_HEIGHT = LOGIN_FRAME_HEIGHT;

    public static final int LOGIN_HEADER_X = 450;
    public static final int LOGIN_HEADER_Y = 25;
    public static final int LOGIN_HEADER_WIDTH = 250;
    public static final int LOGIN_HEADER_HEIGHT = 50;

    public static final int CREDENTIAL_FIELDS_X = 275;
    public static final int USERNAME_FIELD_Y = 285;
    public static final int PASSWORD_FIELD_Y = 390;
    public static final int FIELD_WIDTH = 400;
    public static final int FIELD_HEIGHT = 100;

    public static final int REGISTER_BUTTON_X = 275;
    public static final int LOGIN_BUTTON_X = 525;

    public static final int MAIN_FRAME_BUTTONS_Y = 500;
    public static final int MAIN_FRAME_BUTTONS_WIDTH = 150;
    public static final int MAIN_FRAME_BUTTONS_HEIGHT = 50;

    // -- LessonInfoPlanner -- //

    public static final int LESSON_INFO_VIEWER_WIDTH = 250;
    public static final int LESSON_INFO_VIEWER_HEIGHT = 450;

    public static final int PREVIEW_BLOCK_X = 10;
    public static final int PREVIEW_BLOCK_Y = 150;
    public static final int PREVIEW_BLOCK_WIDTH = LESSON_INFO_VIEWER_WIDTH - 40;
    public static final int PREVIEW_BLOCK_HEIGHT = 100;

    public static final int TEACHER_INPUT_FIELD_X = 10;
    public static final int TEACHER_INPUT_FIELD_Y = 75;
    public static final int TEACHER_INPUT_FIELD_WIDTH = LESSON_INFO_VIEWER_WIDTH - 40;
    public static final int TEACHER_INPUT_FIELD_HEIGHT = 65;

    public static final int SUBMIT_LESSON_CHANGES_X = 10;
    public static final int SUBMIT_LESSON_CHANGES_Y = 350;
    public static final int SUBMIT_LESSON_CHANGES_WIDTH = LESSON_INFO_VIEWER_WIDTH - 40;
    public static final int SUBMIT_LESSON_CHANGES_HEIGHT = 35;


    // -- Menu Button Configuration -- //

    public static final int BUTTON_PANEL_WIDTH = 1000;
    public static final int BUTTON_PANEL_HEIGHT = 75;
    public static final int MENU_BUTTON_PANEL_X = (FRAME_WIDTH - BUTTON_PANEL_WIDTH) / 2;
    public static final int MENU_BUTTON_PANEL_Y = WEEK_CONTAINER_Y + WEEK_CONTAINER_HEIGHT + 25;

    public static final int BUTTON_WIDTH = 150;
    public static final int BUTTON_HEIGHT = 40;

    // -- Create Assignment -- //

    public static final int ASSIGNMENT_PANEL_WIDTH = 380;
    public static final int ASSIGNMENT_PANEL_HEIGHT = 120;

    public static final int ASSIGNMENT_FONT_SIZE = 12;

    //Assignments Bounds
    public static final int VIEW_ALL_ASSIGNMENTS_X = 350;
    public static final int VIEW_ALL_ASSIGNMENTS_Y = 100;
    public static final int VIEW_ALL_ASSIGNMENTS_WIDTH = 400;
    public static final int VIEW_ALL_ASSIGNMENTS_HEIGHT = 500;

    public static final int CREATE_NEW_ASSIGNMENT_X = 800;
    public static final int CREATE_NEW_ASSIGNMENT_Y = 100;
    public static final int CREATE_NEW_ASSIGNMENT_WIDTH = 400;
    public static final int CREATE_NEW_ASSIGNMENT_HEIGHT = 500;

    // -- Assignment Creation Bounds -- //

    //Create Assignment Title
    public static final int ASSIGNMENT_HEADER_X = 100;
    public static final int ASSIGNMENT_HEADER_Y = 0;
    public static final int ASSIGNMENT_HEADER_WIDTH = CREATE_NEW_ASSIGNMENT_WIDTH;
    public static final int ASSIGNMENT_HEADER_HEIGHT = 35;

    //Lesson Option-ComboBox
    public static final int LESSON_OPTIONS_X = 85;
    public static final int LESSON_OPTIONS_Y = 75;
    public static final int LESSON_OPTIONS_WIDTH = CREATE_NEW_ASSIGNMENT_WIDTH / 2 + 50;
    public static final int LESSON_OPTIONS_HEIGHT = 50;

    //Due date TextField
    public static final int DUE_DATE_X = LESSON_OPTIONS_X;
    public static final int DUE_DATE_Y = LESSON_OPTIONS_Y + 65;
    public static final int DUE_DATE_WIDTH = LESSON_OPTIONS_WIDTH;
    public static final int DUE_DATE_HEIGHT = 25;

    //Notes TextField
    public static final int NOTES_X = LESSON_OPTIONS_X;
    public static final int NOTES_Y = LESSON_OPTIONS_Y + 100;
    public static final int NOTES_WIDTH = LESSON_OPTIONS_WIDTH;
    public static final int NOTES_HEIGHT = 25;

    //Completed CheckBox
    public static final int CHECKBOX_X = LESSON_OPTIONS_X;
    public static final int CHECKBOX_Y = NOTES_Y + 50;
    public static final int CHECKBOX_WIDTH = LESSON_OPTIONS_WIDTH;
    public static final int CHECKBOX_HEIGHT = 25;

    //Submit button
    public static final int SUBMIT_BUTTON_X = 100;
    public static final int SUBMIT_BUTTON_Y = 425;
    public static final int SUBMIT_BUTTON_WIDTH = CREATE_NEW_ASSIGNMENT_WIDTH / 2;
    public static final int SUBMIT_BUTTON_HEIGHT = 50;

    public static final int SORT_CONFIGURATIONS_X = VIEW_ALL_ASSIGNMENTS_X;
    public static final int SORT_CONFIGURATIONS_Y = VIEW_ALL_ASSIGNMENTS_Y - 25;
    public static final int SORT_CONFIGURATIONS_WIDTH = 100;
    public static final int SORT_CONFIGURATIONS_HEIGHT = 25;

    // -- Lesson Editor Bounds -- //

    public static final int LESSON_EDITOR_WIDTH = 220;
    public static final int LESSON_EDITOR_HEIGHT = 325;

    public static final int LESSON_HEADER_X = LESSON_EDITOR_WIDTH / 4;
    public static final int LESSON_HEADER_Y = -25;
    public static final int LESSON_HEADER_WIDTH = LESSON_EDITOR_WIDTH;
    public static final int LESSON_HEADER_HEIGHT = 100;

    public static final int LESSON_EDITOR_OPTIONS_X = LESSON_HEADER_X - 25;
    public static final int LESSON_EDITOR_OPTIONS_Y = LESSON_OPTIONS_Y;
    public static final int LESSON_EDITOR_OPTIONS_WIDTH = 150;
    public static final int LESSON_EDITOR_OPTIONS_HEIGHT = 50;

    public static final int LESSON_EDITOR_SUBMIT_X = LESSON_HEADER_X - 25;
    public static final int LESSON_EDITOR_SUBMIT_Y = LESSON_HEADER_Y + 265;
    public static final int LESSON_EDITOR_SUBMIT_WIDTH = LESSON_EDITOR_OPTIONS_WIDTH;
    public static final int LESSON_EDITOR_SUBMIT_HEIGHT = LESSON_EDITOR_OPTIONS_HEIGHT - 25;

    // -- Colors -- //
    public static final Color TRANSPARENT = new Color(0, 0, 0, 0);
    public static final Color ASSIGNMENT_PANEL_COLOR = new Color(245, 245, 245);
    public static final Color ASSIGNMENT_DASHBOARD_BACKGROUND = new Color(220, 220, 220);

}