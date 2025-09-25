package org.example.NaukriProfileUpdater;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;

public class ProfileUpdater {

    static  Path path = Paths.get("src/main/resources/logs.txt");

    public static void focusConsole(Robot robot) throws InterruptedException {
        // Adjust these coordinates based on your screen resolution and DevTools layout
        int screenWidth = Toolkit.getDefaultToolkit().getScreenSize().width;
        int screenHeight = Toolkit.getDefaultToolkit().getScreenSize().height;

        // Typical DevTools console input is near the bottom-right
        int x = (int) (screenWidth * 0.85);  // 85% from left
        int y = (int) (screenHeight * 0.75); // 95% from top

        // Move mouse to that location
        robot.mouseMove(x, y);

        // Click to focus
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);

        // Small delay to ensure focus
        Thread.sleep(200);
    }

    public static void main(String[] args) throws URISyntaxException {

        StringBuilder urlBuilder = new StringBuilder("https://www.naukri.com/mnjuser/profile");

        String url = urlBuilder.toString();
        System.out.println("🌐 Opening Naukri profile: " + url);


        try {
            // Open in default browser
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
                System.out.println("✅ Naukri profile opened successfully in your default browser!");

                // Wait for page to load
                System.out.println("⏳ Waiting for page to load...");
                Thread.sleep(1000);
                System.out.println("\n🤖 AUTOMATICALLY EXECUTING JAVASCRIPT:");
                System.out.println("=".repeat(50));


                try {
                    Robot robot = new Robot();


                    // Open developer console
                    System.out.println("💻 Opening developer console...");
                    robot.keyPress(KeyEvent.VK_F12);
                    robot.keyRelease(KeyEvent.VK_F12);
                    Thread.sleep(1000);

                    String[] jsCommands = {
                            "document.querySelector('span.edit.icon').click();",
                            "let ta=document.getElementById('resumeHeadlineTxt')",
                            "let x= ta.value.endsWith(' ')",
                            "ta.value = x?ta.value.slice(0,-1):ta.value+' ';",
                            "ta.dispatchEvent(new Event('input'));",
                            "ta.dispatchEvent(new Event('change'));" ,
                            "document.querySelector('button.btn-dark-ot[type=\"submit\"]').click();"
                    };


                    for (String command : jsCommands) {
                        System.out.println("📝 Executing: " + command);

                        focusConsole(robot);
                        // Clear the console first
                        robot.keyPress(KeyEvent.VK_CONTROL);
                        robot.keyPress(KeyEvent.VK_L);
                        robot.keyRelease(KeyEvent.VK_L);
                        robot.keyRelease(KeyEvent.VK_CONTROL);

                        Thread.sleep(1000);

                        // Type the JavaScript command character by character
                        typeJavaScriptCommand(robot, command);

                        Thread.sleep(1000);

                        // Press Enter to execute
                        robot.keyPress(KeyEvent.VK_ENTER);
                        robot.keyRelease(KeyEvent.VK_ENTER);

                        Thread.sleep(2000);

                        // Check if we're in edit mode by pressing Escape
                        robot.keyPress(KeyEvent.VK_ESCAPE);
                        robot.keyRelease(KeyEvent.VK_ESCAPE);

                        Thread.sleep(1000);
                    }

                    System.out.println("✅ JavaScript execution completed!");
                    System.out.println("💡 Developer console is still open - you can see the results there.");

                    String text = LocalDate.now()+" ✅ JavaScript execution completed!\n";

                    Files.write(path, text.getBytes(), java.nio.file.StandardOpenOption.APPEND);

                } catch (AWTException e) {

                    String text = LocalDate.now()+" ⚠️ JavaScript execution Failed! : exception : "+e.toString()+"\n";
                    Files.write(path, text.getBytes(), java.nio.file.StandardOpenOption.APPEND);
                    throw new RuntimeException(e);
                }


            }


        } catch (InterruptedException | IOException e) {
            System.out.println("✅ opening browser failed!"+e.toString());
            throw new RuntimeException(e);
        }

    }

    private static void typeJavaScriptCommand(Robot robot, String command) {
        for (char c : command.toCharArray()) {
            try {
                switch (c) {
                    case '.':
                        robot.keyPress(KeyEvent.VK_PERIOD);
                        robot.keyRelease(KeyEvent.VK_PERIOD);
                        break;
                    case '(':
                        robot.keyPress(KeyEvent.VK_SHIFT);
                        robot.keyPress(KeyEvent.VK_9);
                        robot.keyRelease(KeyEvent.VK_9);
                        robot.keyRelease(KeyEvent.VK_SHIFT);
                        break;
                    case ')':
                        robot.keyPress(KeyEvent.VK_SHIFT);
                        robot.keyPress(KeyEvent.VK_0);
                        robot.keyRelease(KeyEvent.VK_0);
                        robot.keyRelease(KeyEvent.VK_SHIFT);
                        break;
                    case '[':
                        robot.keyPress(KeyEvent.VK_OPEN_BRACKET);
                        robot.keyRelease(KeyEvent.VK_OPEN_BRACKET);
                        break;
                    case ']':
                        robot.keyPress(KeyEvent.VK_CLOSE_BRACKET);
                        robot.keyRelease(KeyEvent.VK_CLOSE_BRACKET);
                        break;
                    case '"':
                        robot.keyPress(KeyEvent.VK_SHIFT);
                        robot.keyPress(KeyEvent.VK_QUOTE);
                        robot.keyRelease(KeyEvent.VK_QUOTE);
                        robot.keyRelease(KeyEvent.VK_SHIFT);
                        break;
                    case '=':
                        robot.keyPress(KeyEvent.VK_EQUALS);
                        robot.keyRelease(KeyEvent.VK_EQUALS);
                        break;
                    case '>':
                        robot.keyPress(KeyEvent.VK_GREATER);
                        robot.keyRelease(KeyEvent.VK_GREATER);
                        break;
                    case '*':
                        robot.keyPress(KeyEvent.VK_ASTERISK);
                        robot.keyRelease(KeyEvent.VK_ASTERISK);
                        break;
                    case '\\':
                        robot.keyPress(KeyEvent.VK_BACK_SLASH);
                        robot.keyRelease(KeyEvent.VK_BACK_SLASH);
                        break;
                    case ' ':
                        robot.keyPress(KeyEvent.VK_SPACE);
                        robot.keyRelease(KeyEvent.VK_SPACE);
                        break;
                    case ':':
                        robot.keyPress(KeyEvent.VK_SHIFT);
                        robot.keyPress(KeyEvent.VK_SEMICOLON);
                        robot.keyRelease(KeyEvent.VK_SEMICOLON);
                        robot.keyRelease(KeyEvent.VK_SHIFT);
                        break;
                    case '?':
                        robot.keyPress(KeyEvent.VK_SHIFT);
                        robot.keyPress(KeyEvent.VK_SLASH);
                        robot.keyRelease(KeyEvent.VK_SLASH);
                        robot.keyRelease(KeyEvent.VK_SHIFT);
                        break;
                    case '+':
                        robot.keyPress(KeyEvent.VK_ADD);
                        robot.keyRelease(KeyEvent.VK_ADD);
                        break;
                    default:
                        if (Character.isUpperCase(c)) {
                            // Handle uppercase letters with Shift key
                            robot.keyPress(KeyEvent.VK_SHIFT);
                            int keyCode = KeyEvent.getExtendedKeyCodeForChar(Character.toLowerCase(c));
                            if (keyCode != KeyEvent.VK_UNDEFINED) {
                                robot.keyPress(keyCode);
                                robot.keyRelease(keyCode);
                            }
                            robot.keyRelease(KeyEvent.VK_SHIFT);
                        } else {
                            // Handle lowercase letters and other characters
                            int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
                            if (keyCode != KeyEvent.VK_UNDEFINED) {
                                robot.keyPress(keyCode);
                                robot.keyRelease(keyCode);
                            }
                        }
                        break;
                }
                Thread.sleep(50); // Small delay between keystrokes
            } catch (Exception e) {
                // Skip problematic characters
            }
        }
    }
}
