package Whatsapp;

import java.util.*;

public class whatsApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserRepository userRepo = new UserRepository();
        UserService userService = new UserService(userRepo);
        MessageService messageService = new MessageService();
        GroupService groupService = new GroupService();

        userService.register(new User("01", "Abdul Latheef MM"));
        userService.register(new User("02", "Shree Ram Sunder T"));
        userService.register(new User("03", "Yashvanth KP"));
        userService.register(new User("04", "Sri Suriya "));
        userService.register(new User("05", "Rajat Jaiswal"));
        userService.register(new User("06", "Sri Ram"));
        userService.register(new User("07", "Sridharan"));
        userService.register(new User("08", "Veera Vasanthan"));
        userService.register(new User("09", "Vishnu Sivaprakash S"));
        userService.register(new User("10", "Vishnu Yogesh"));
        userService.register(new User("11", "Suthish Balaji R"));
        userService.register(new User("12", "Tarun J"));

        while (true) {

            System.out.println("\n===== WhatsApp Login =====");
            for (User u : userRepo.findAll().values()) {
                System.out.println(u.userId + " - " + u.userName);
            }
            System.out.println("--------------------------");
            System.out.println("0 - Exit");
            System.out.println("--------------------------");
            System.out.print("Login with User ID: ");

            String loginId = sc.nextLine();
            if (loginId.equals("0")) break;

            User loggedInUser = userService.login(loginId);

            if (loggedInUser == null) {
                System.out.println("Invalid User.!");
                continue;
            }

            System.out.println("\nLogged in as: " + loggedInUser.userName);

            while (true) {

                System.out.println("\n1. Send Message");
                System.out.println("2. View Messages");
                System.out.println("3. Logout\n");
                System.out.print("Choose: ");

                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) {

                    System.out.print("Enter Message: ");
                    String text = sc.nextLine();

                    System.out.println("\n1. Individual");
                    System.out.println("2. Group\n");
                    System.out.print("Send To: ");
                    int type = Integer.parseInt(sc.nextLine());

                    if (type == 1) {

                        System.out.print("Enter Receiver ID: ");
                        String receiverId = sc.nextLine();

                        if (userRepo.find(receiverId) == null) {
                            System.out.println("User not found.!");
                            continue;
                        }

                        Message msg = new Message(
                                loggedInUser.userId,
                                receiverId,
                                text
                        );
                        messageService.sendMessage(msg);
                        System.out.println("Message sent ✔");
                    }

                    else if (type == 2) {

                        Collection<Group> groups = groupService.getAllGroups();

                        System.out.println("\n1. Existing Group");
                        System.out.println("2. Create New Group");
                        System.out.print("Choose: ");
                        int gChoice = Integer.parseInt(sc.nextLine());

                        Group selectedGroup = null;

                        if (gChoice == 1) {

                            if (groups.isEmpty()) {
                                System.out.println("❌ No existing groups available");
                                continue;
                            }

                            System.out.println("\nAvailable Groups:");
                            for (Group g : groups) {
                                System.out.println(
                                        g.groupId + " - " +
                                        g.groupName + " Members: " + g.members
                                );
                            }

                            System.out.print("Enter Group ID: ");
                            String gid = sc.nextLine();

                            for (Group g : groups) {
                                if (g.groupId.equals(gid)) {
                                    selectedGroup = g;
                                    break;
                                }
                            }
                        }

                        else if (gChoice == 2) {

                            System.out.print("Enter Group Name: ");
                            String gname = sc.nextLine();

                            System.out.print("Enter Member IDs (comma separated): ");
                            String[] ids = sc.nextLine().split(",");

                            List<String> members = new ArrayList<>();
                            for (String id : ids) {
                                members.add(id.trim());
                            }

                            selectedGroup = groupService.createGroup(gname, members);
                            System.out.println("Group created with ID: " + selectedGroup.groupId);
                        }

                        if (selectedGroup != null) {
                            groupService.sendGroupMessage(
                                    loggedInUser.userId,
                                    selectedGroup,
                                    text
                            );
                            System.out.println("Group message sent ✔");
                        }
                    }
                }

                else if (choice == 2) {

                    System.out.println("\nInbox:");
                    List<Message> inbox =
                            messageService.receiveMessage(loggedInUser.userId);

                    if (inbox.isEmpty()) {
                        System.out.println("No messages");
                    } else {
                        for (Message m : inbox) {
                            System.out.println(
                                    "From " + m.messageFrom +
                                    " : " + m.actualMessage
                            );
                        }
                    }
                }

                else if (choice == 3) {
                    System.out.println("Logged out");
                    break;
                }
            }
        }
        sc.close();
    }
}
