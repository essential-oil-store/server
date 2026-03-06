package service.admin.user.delete;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import exception.ValidationException;

public class AdminDeleteUsersCommand {
    private final List<Integer> userIds;

    public AdminDeleteUsersCommand(List<Integer> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            throw new ValidationException("userIds is required");
        }

        Set<Integer> uniqueIds = new LinkedHashSet<>();
        for (Integer userId : userIds) {
            if (userId == null || userId <= 0) {
                throw new ValidationException("Each userId must be greater than 0");
            }
            uniqueIds.add(userId);
        }
        this.userIds = new ArrayList<>(uniqueIds);
    }

    public List<Integer> getUserIds() {
        return userIds;
    }
}
