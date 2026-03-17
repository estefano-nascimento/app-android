package com.adobe.marketing.mobile;

import android.content.Intent;
import android.os.Build;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import com.google.firebase.messaging.RemoteMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MessagingPushPayload {
    private static final int ACTION_BUTTON_CAPACITY = 3;
    static final String SELF_TAG = "MessagingPushPayload";
    private List<ActionButton> actionButtons;
    private ActionType actionType;
    private String actionUri;
    private int badgeCount;
    private String body;
    private String channelId;
    private Map<String, String> data;
    private String icon;
    private String imageUrl;
    private String inappMessageId;
    private String messageId;
    private int notificationImportance;
    private int notificationPriority = 0;
    private int notificationVisibility;
    private String sound;
    private String title;
    static final Map<String, Integer> notificationImportanceMap = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.1
        {
            put("PRIORITY_MIN", 1);
            put("PRIORITY_LOW", 2);
            put("PRIORITY_DEFAULT", 3);
            put("PRIORITY_HIGH", 4);
            put("PRIORITY_MAX", 5);
        }
    };
    static final Map<String, Integer> notificationVisibilityMap = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.2
        {
            put("PRIVATE", 0);
            put("PUBLIC", 1);
            put("SECRET", -1);
        }
    };
    static final Map<String, Integer> notificationPriorityMap = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.3
        {
            put("PRIORITY_MIN", -2);
            put("PRIORITY_LOW", -1);
            put("PRIORITY_DEFAULT", 0);
            put("PRIORITY_HIGH", 1);
            put("PRIORITY_MAX", 2);
        }
    };
    private static final List<String> pushPayloadKeys = new ArrayList<String>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.4
        {
            add(MessagingConstants.Push.PayloadKeys.TITLE);
            add(MessagingConstants.Push.PayloadKeys.BODY);
            add(MessagingConstants.Push.PayloadKeys.SOUND);
            add(MessagingConstants.Push.PayloadKeys.BADGE_NUMBER);
            add(MessagingConstants.Push.PayloadKeys.NOTIFICATION_VISIBILITY);
            add(MessagingConstants.Push.PayloadKeys.NOTIFICATION_PRIORITY);
            add(MessagingConstants.Push.PayloadKeys.CHANNEL_ID);
            add(MessagingConstants.Push.PayloadKeys.ICON);
            add(MessagingConstants.Push.PayloadKeys.IMAGE_URL);
            add(MessagingConstants.Push.PayloadKeys.ACTION_TYPE);
            add(MessagingConstants.Push.PayloadKeys.ACTION_URI);
            add(MessagingConstants.Push.PayloadKeys.ACTION_BUTTONS);
            add(MessagingConstants.Push.PayloadKeys.INAPP_MESSAGE_ID);
        }
    };

    public enum ActionType {
        DEEPLINK,
        WEBURL,
        DISMISS,
        OPENAPP,
        NONE
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class NotificationPriorities {
        static final String PRIORITY_DEFAULT = "PRIORITY_DEFAULT";
        static final String PRIORITY_HIGH = "PRIORITY_HIGH";
        static final String PRIORITY_LOW = "PRIORITY_LOW";
        static final String PRIORITY_MAX = "PRIORITY_MAX";
        static final String PRIORITY_MIN = "PRIORITY_MIN";

        NotificationPriorities() {
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class NotificationVisibility {
        static final String PRIVATE = "PRIVATE";
        static final String PUBLIC = "PUBLIC";
        static final String SECRET = "SECRET";

        NotificationVisibility() {
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class ActionButtonType {
        static final String DEEPLINK = "DEEPLINK";
        static final String OPENAPP = "OPENAPP";
        static final String WEBURL = "WEBURL";

        ActionButtonType() {
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class ActionButtons {
        static final String LABEL = "label";
        static final String TYPE = "type";
        static final String URI = "uri";

        ActionButtons() {
        }
    }

    public MessagingPushPayload(RemoteMessage remoteMessage) {
        this.notificationImportance = Build.VERSION.SDK_INT >= 24 ? 3 : 0;
        this.notificationVisibility = 0;
        this.actionButtons = new ArrayList(3);
        if (remoteMessage == null) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create MessagingPushPayload, remote message is null", new Object[0]);
            return;
        }
        if (remoteMessage.getData().isEmpty()) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create MessagingPushPayload, remote message data payload is null", new Object[0]);
            return;
        }
        String messageId = remoteMessage.getMessageId();
        if (StringUtils.isNullOrEmpty(messageId)) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create MessagingPushPayload, message id is null or empty", new Object[0]);
        } else {
            this.messageId = messageId;
            init(remoteMessage.getData());
        }
    }

    public MessagingPushPayload(Map<String, String> map) {
        this.notificationImportance = Build.VERSION.SDK_INT >= 24 ? 3 : 0;
        this.notificationVisibility = 0;
        this.actionButtons = new ArrayList(3);
        init(map);
    }

    private void init(Map<String, String> map) {
        this.data = map;
        if (map == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Payload extraction failed because data provided is null", new Object[0]);
            return;
        }
        this.title = map.get(MessagingConstants.Push.PayloadKeys.TITLE);
        this.body = map.get(MessagingConstants.Push.PayloadKeys.BODY);
        this.sound = map.get(MessagingConstants.Push.PayloadKeys.SOUND);
        this.channelId = map.get(MessagingConstants.Push.PayloadKeys.CHANNEL_ID);
        this.icon = map.get(MessagingConstants.Push.PayloadKeys.ICON);
        this.actionUri = map.get(MessagingConstants.Push.PayloadKeys.ACTION_URI);
        this.imageUrl = map.get(MessagingConstants.Push.PayloadKeys.IMAGE_URL);
        this.inappMessageId = map.get(MessagingConstants.Push.PayloadKeys.INAPP_MESSAGE_ID);
        try {
            String str = map.get(MessagingConstants.Push.PayloadKeys.BADGE_NUMBER);
            if (str != null) {
                this.badgeCount = Integer.parseInt(str);
            }
        } catch (NumberFormatException e) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Exception in converting notification badge count to int - %s", e.getLocalizedMessage());
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.notificationImportance = getNotificationImportanceFromString(map.get(MessagingConstants.Push.PayloadKeys.NOTIFICATION_PRIORITY));
        } else {
            this.notificationPriority = getNotificationPriorityFromString(map.get(MessagingConstants.Push.PayloadKeys.NOTIFICATION_PRIORITY));
        }
        this.notificationVisibility = getNotificationVisibilityFromString(map.get(MessagingConstants.Push.PayloadKeys.NOTIFICATION_VISIBILITY));
        this.actionType = getActionTypeFromString(map.get(MessagingConstants.Push.PayloadKeys.ACTION_TYPE));
        this.actionButtons = getActionButtonsFromString(map.get(MessagingConstants.Push.PayloadKeys.ACTION_BUTTONS));
    }

    public void putDataInExtras(Intent intent) {
        if (this.data == null || intent == null) {
            return;
        }
        for (String str : pushPayloadKeys) {
            String str2 = this.data.get(str);
            if (!StringUtils.isNullOrEmpty(str2)) {
                intent.putExtra(str, str2);
            }
        }
    }

    private int getNotificationPriorityFromString(String str) {
        Integer num;
        if (str == null || (num = notificationPriorityMap.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    private int getNotificationImportanceFromString(String str) {
        Integer num;
        if (StringUtils.isNullOrEmpty(str) || (num = notificationImportanceMap.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    private int getNotificationVisibilityFromString(String str) {
        Integer num;
        if (StringUtils.isNullOrEmpty(str) || (num = notificationVisibilityMap.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.adobe.marketing.mobile.MessagingPushPayload.ActionType getActionTypeFromString(java.lang.String r5) {
        /*
            r4 = this;
            boolean r0 = com.adobe.marketing.mobile.util.StringUtils.isNullOrEmpty(r5)
            if (r0 == 0) goto L9
            com.adobe.marketing.mobile.MessagingPushPayload$ActionType r5 = com.adobe.marketing.mobile.MessagingPushPayload.ActionType.NONE
            return r5
        L9:
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = -1738457701(0xffffffff98613d9b, float:-2.9111671E-24)
            r2 = 2
            r3 = 1
            if (r0 == r1) goto L36
            r1 = -545209481(0xffffffffdf80c377, float:-1.855678E19)
            if (r0 == r1) goto L2c
            r1 = 1411860198(0x542746e6, float:2.873796E12)
            if (r0 == r1) goto L22
            goto L40
        L22:
            java.lang.String r0 = "DEEPLINK"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L40
            r5 = r2
            goto L41
        L2c:
            java.lang.String r0 = "OPENAPP"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L40
            r5 = r3
            goto L41
        L36:
            java.lang.String r0 = "WEBURL"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L40
            r5 = 0
            goto L41
        L40:
            r5 = -1
        L41:
            if (r5 == 0) goto L50
            if (r5 == r3) goto L4d
            if (r5 == r2) goto L4a
            com.adobe.marketing.mobile.MessagingPushPayload$ActionType r5 = com.adobe.marketing.mobile.MessagingPushPayload.ActionType.NONE
            return r5
        L4a:
            com.adobe.marketing.mobile.MessagingPushPayload$ActionType r5 = com.adobe.marketing.mobile.MessagingPushPayload.ActionType.DEEPLINK
            return r5
        L4d:
            com.adobe.marketing.mobile.MessagingPushPayload$ActionType r5 = com.adobe.marketing.mobile.MessagingPushPayload.ActionType.OPENAPP
            return r5
        L50:
            com.adobe.marketing.mobile.MessagingPushPayload$ActionType r5 = com.adobe.marketing.mobile.MessagingPushPayload.ActionType.WEBURL
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.MessagingPushPayload.getActionTypeFromString(java.lang.String):com.adobe.marketing.mobile.MessagingPushPayload$ActionType");
    }

    private List<ActionButton> getActionButtonsFromString(String str) {
        if (str == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Exception in converting actionButtons json string to json object, Error : actionButtons is null", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                ActionButton actionButton = getActionButton(jSONArray.getJSONObject(i));
                if (actionButton != null) {
                    arrayList.add(actionButton);
                }
            }
            return arrayList;
        } catch (JSONException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception in converting actionButtons json string to json object, Error : %s", e.getLocalizedMessage());
            return null;
        }
    }

    private ActionButton getActionButton(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("label");
            if (string.isEmpty()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Label is empty", new Object[0]);
                return null;
            }
            String string2 = jSONObject.getString("type");
            String strOptString = (string2.equals("WEBURL") || string2.equals("DEEPLINK")) ? jSONObject.optString("uri") : null;
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Creating an ActionButton with label (%s), uri (%s), and type (%s)", string, strOptString, string2);
            return new ActionButton(string, strOptString, string2);
        } catch (JSONException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception in converting actionButtons json string to json object, Error : %s", e.getLocalizedMessage());
            return null;
        }
    }

    public class ActionButton {
        private final String label;
        private final String link;
        private final ActionType type;

        public ActionButton(String str, String str2, String str3) {
            this.label = str;
            this.link = str2;
            this.type = MessagingPushPayload.this.getActionTypeFromString(str3);
        }

        public ActionType getType() {
            return this.type;
        }

        public String getLink() {
            return this.link;
        }

        public String getLabel() {
            return this.label;
        }
    }

    boolean isSilentPushMessage() {
        return this.data != null && this.title == null && this.body == null;
    }

    public String getTitle() {
        return this.title;
    }

    public String getSound() {
        return this.sound;
    }

    public int getNotificationVisibility() {
        return this.notificationVisibility;
    }

    public int getNotificationPriority() {
        return this.notificationPriority;
    }

    public int getNotificationImportance() {
        return this.notificationImportance;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getIcon() {
        return this.icon;
    }

    public Map<String, String> getData() {
        return this.data;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getBody() {
        return this.body;
    }

    public int getBadgeCount() {
        return this.badgeCount;
    }

    public String getActionUri() {
        return this.actionUri;
    }

    public ActionType getActionType() {
        return this.actionType;
    }

    public List<ActionButton> getActionButtons() {
        return this.actionButtons;
    }
}
