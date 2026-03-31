package com.jukusoft.erp.core.permission;

import com.jukusoft.data.repository.GroupRepository;
import com.jukusoft.data.repository.PermissionRepository;
import com.jukusoft.erp.lib.permission.PermissionManager;
import com.jukusoft.erp.lib.permission.PermissionService;
import io.vertx.core.json.JsonArray;

public class PermissionManagerImpl implements PermissionManager {

    protected PermissionRepository permissionRepository = null;
    protected PermissionService permissionService = null;

    public PermissionManagerImpl (GroupRepository groupRepository, PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    public void setPermissionService(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @Override
    public boolean hasPermission(long userID, String permissionName) {
        if (this.permissionService == null) {
            throw new IllegalStateException("PermissionService has not been set on PermissionManagerImpl.");
        }

        JsonArray permissions = this.permissionService.listUserPermissions(userID);
        return permissions != null && permissions.contains(permissionName);
    }

}
