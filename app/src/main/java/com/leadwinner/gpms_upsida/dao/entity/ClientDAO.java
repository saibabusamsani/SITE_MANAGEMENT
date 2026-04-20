package com.leadwinner.gpms_upsida.dao.entity;

import android.content.Context;

import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;

import java.util.ArrayList;
import java.util.List;

public class ClientDAO {
    // Save or update clients (preserving the original method signature)
    public static void saveOrUpdateClient(Context context, List<ClientEntity> clientList, long syncTime) {
        List<ClientRoomEntity> clientRoomEntities = mapToRoomEntity(clientList);
        if (syncTime == 0) {
            GPMSRoomDataBase.getDatabase(context).clientRoomDao().insertAll(clientRoomEntities);  // Bulk insert all clients
        } else {
            deleteClients(context);
            GPMSRoomDataBase.getDatabase(context).clientRoomDao().insertAll(clientRoomEntities);  // Bulk insert after deleting existing clients
        }
    }

    private static List<ClientRoomEntity> mapToRoomEntity(List<ClientEntity> clientList) {
        List<ClientRoomEntity> roomEntities = new ArrayList<>();
        for (ClientEntity clientEntity : clientList) {
            ClientRoomEntity roomEntity = new ClientRoomEntity();
            roomEntity.setClientCode(clientEntity.getClientCode());
            roomEntity.setClientName(clientEntity.getClientName());
            roomEntity.setAbbreviation(clientEntity.getAbbreviation());
            roomEntities.add(roomEntity);
        }
        return roomEntities;
    }

    // Reverse helper method to map ClientRoomEntity to ClientEntity
    private static List<ClientEntity> mapToResponseEntity(List<ClientRoomEntity> clientRoomEntities) {
        List<ClientEntity> clientEntities = new ArrayList<>();
        for (ClientRoomEntity roomEntity : clientRoomEntities) {
            ClientEntity clientEntity = new ClientEntity(
                    roomEntity.getClientCode(),
                    roomEntity.getClientName(),
                    roomEntity.getAbbreviation()
            );
            clientEntities.add(clientEntity);
        }
        return clientEntities;
    }


    // Load all clients (preserving the original method signature)
    public static List<ClientEntity> loadAllClients(Context context) {
        return mapToResponseEntity(GPMSRoomDataBase.getDatabase(context).clientRoomDao().loadAllClients());
    }

    // Delete all clients (preserving the original method signature)
    public static void deleteClients(Context context) {
        GPMSRoomDataBase.getDatabase(context).clientRoomDao().deleteAllClients();  // Delete all clients using Room
    }

    // Get a client by clientCode (preserving the original method signature)
    public static String gtClientName(Context context, int clientCode) {
        ClientRoomEntity client = GPMSRoomDataBase.getDatabase(context).clientRoomDao().getClientByCode(clientCode);
        return client != null ? client.getClientName() : "";  // Return the client name or empty string
    }
}



