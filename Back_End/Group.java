package Whatsapp;
import java.util.*;

class GroupRepository {

    static Map<String, Group> groupDB = new HashMap<>();
    private static int groupCounter = 1;

    public String generateGroupId() {
        return "G" + groupCounter++;
    }

    public void save(Group g) {
        groupDB.put(g.groupId, g);
    }

    public Group find(String groupId) {
        return groupDB.get(groupId);
    }

    public Collection<Group> findAll() {
        return groupDB.values();
    }
}

class GroupService {

    GroupRepository groupRepo = new GroupRepository();
    MessageService messageService = new MessageService();

    public Group createGroup(String name, List<String> members) {
        String gid = groupRepo.generateGroupId();
        Group g = new Group(gid, name, members);
        groupRepo.save(g);
        return g;
    }

    public Collection<Group> getAllGroups() {
        return groupRepo.findAll();
    }

    public void sendGroupMessage(String senderId, Group g, String text) {
        for (String memberId : g.members) {
            if (!memberId.equals(senderId)) {
                Message msg = new Message(
                        senderId,
                        memberId,
                        "[Group: " + g.groupName + "] " + text
                );
                messageService.sendMessage(msg);
            }
        }
    }
}


class Group {
    String groupId;
    String groupName;
    List<String> members = new ArrayList<>();

    public Group(String id, String name, List<String> members) {
        this.groupId = id;
        this.groupName = name;
        this.members.addAll(members);
    }
}
