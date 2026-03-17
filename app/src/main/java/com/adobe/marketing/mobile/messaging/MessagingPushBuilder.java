package com.adobe.marketing.mobile.messaging;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.MessagingPushPayload;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.util.StringUtils;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes4.dex */
class MessagingPushBuilder {
    private static final String DEFAULT_CHANNEL_ID = "AJOPushChannel";
    private static final String DEFAULT_CHANNEL_NAME = "General Notifications";
    private static final String SELF_TAG = "MessagingPushBuilder";

    private static boolean isValidIcon(int i) {
        return i > 0;
    }

    MessagingPushBuilder() {
    }

    static Notification build(MessagingPushPayload messagingPushPayload, Context context) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, createChannelAndGetChannelID(messagingPushPayload, context));
        builder.ColorUtils((CharSequence) messagingPushPayload.getTitle());
        builder.FlutterError((CharSequence) messagingPushPayload.getBody());
        builder.ColorUtilsCompanion(messagingPushPayload.getBadgeCount());
        builder.FlutterError(messagingPushPayload.getNotificationPriority());
        builder.FlutterError(true);
        setSmallIcon(builder, messagingPushPayload, context);
        setVisibility(builder, messagingPushPayload);
        addActionButtons(builder, messagingPushPayload, context);
        setSound(builder, messagingPushPayload, context);
        setNotificationClickAction(builder, messagingPushPayload, context);
        setNotificationDeleteAction(builder, messagingPushPayload, context);
        return buildNotification(builder, messagingPushPayload);
    }

    private static String createChannelAndGetChannelID(MessagingPushPayload messagingPushPayload, Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return messagingPushPayload.getChannelId() == null ? DEFAULT_CHANNEL_ID : messagingPushPayload.getChannelId();
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        String channelId = messagingPushPayload.getChannelId();
        if (channelId != null && notificationManager.getNotificationChannel(channelId) != null) {
            StringBuilder sb = new StringBuilder("Channel exists for channel ID: ");
            sb.append(channelId);
            sb.append(". Using the same for push notification.");
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return channelId;
        }
        StringBuilder sb2 = new StringBuilder("Channel does not exist for channel ID obtained from payload ( ");
        sb2.append(channelId);
        sb2.append("). Using the Messaging Extension's default channel.");
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, sb2.toString(), new Object[0]);
        if (notificationManager.getNotificationChannel(DEFAULT_CHANNEL_ID) != null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Channel already exists for the default channel ID: AJOPushChannel", new Object[0]);
            return DEFAULT_CHANNEL_ID;
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Creating a new channel for the default channel ID: AJOPushChannel.", new Object[0]);
        notificationManager.createNotificationChannel(ComponentDialog$$ExternalSyntheticApiModelOutline0.ap_(DEFAULT_CHANNEL_ID, DEFAULT_CHANNEL_NAME, 3));
        return DEFAULT_CHANNEL_ID;
    }

    private static void setSmallIcon(NotificationCompat.Builder builder, MessagingPushPayload messagingPushPayload, Context context) {
        int smallIconWithResourceName = MessagingPushUtils.getSmallIconWithResourceName(messagingPushPayload.getIcon(), context);
        int smallIconResourceID = MobileCore.getSmallIconResourceID();
        if (isValidIcon(smallIconWithResourceName)) {
            builder.ColorUtils(smallIconWithResourceName);
            return;
        }
        if (isValidIcon(smallIconResourceID)) {
            builder.ColorUtils(smallIconResourceID);
            return;
        }
        int defaultAppIcon = MessagingPushUtils.getDefaultAppIcon(context);
        if (isValidIcon(defaultAppIcon)) {
            builder.ColorUtils(defaultAppIcon);
        } else {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "No valid small icon found. Notification will not be displayed.", new Object[0]);
        }
    }

    private static void setSound(NotificationCompat.Builder builder, MessagingPushPayload messagingPushPayload, Context context) {
        if (!StringUtils.isNullOrEmpty(messagingPushPayload.getSound())) {
            builder.IsEnabledMessage(MessagingPushUtils.getSoundUriForResourceName(messagingPushPayload.getSound(), context));
        } else {
            builder.IsEnabledMessage(RingtoneManager.getDefaultUri(2));
        }
    }

    private static Notification buildNotification(NotificationCompat.Builder builder, MessagingPushPayload messagingPushPayload) throws Throwable {
        if (StringUtils.isNullOrEmpty(messagingPushPayload.getImageUrl())) {
            return builder.FlutterError();
        }
        if (Build.VERSION.SDK_INT >= 34 && MessagingPushUtils.isGifContent(messagingPushPayload.getImageUrl())) {
            return downloadGifThenBuildNotification(builder, messagingPushPayload);
        }
        Bitmap bitmapDownload = MessagingPushUtils.download(messagingPushPayload.getImageUrl());
        if (bitmapDownload == null) {
            return builder.FlutterError();
        }
        NotificationCompat.BigPictureStyle bigPictureStyle = new NotificationCompat.BigPictureStyle();
        bigPictureStyle.ColorUtils(bitmapDownload);
        builder.ColorUtilsCompanion(bigPictureStyle);
        return builder.FlutterError();
    }

    private static Notification downloadGifThenBuildNotification(final NotificationCompat.Builder builder, final MessagingPushPayload messagingPushPayload) {
        return (Notification) CompletableFuture.supplyAsync(new Supplier() { // from class: com.adobe.marketing.mobile.messaging.MessagingPushBuilder$$ExternalSyntheticLambda3
            @Override // java.util.function.Supplier
            public final Object get() {
                return MessagingPushBuilder.lambda$downloadGifThenBuildNotification$0(messagingPushPayload, builder);
            }
        }).thenApply(new Function() { // from class: com.adobe.marketing.mobile.messaging.MessagingPushBuilder$$ExternalSyntheticLambda4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((NotificationCompat.Builder) obj).FlutterError();
            }
        }).join();
    }

    static /* synthetic */ NotificationCompat.Builder lambda$downloadGifThenBuildNotification$0(MessagingPushPayload messagingPushPayload, NotificationCompat.Builder builder) {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        CacheResult cacheResult = (CacheResult) MessagingPushUtils.downloadAndCacheAsset(scheduledExecutorServiceNewSingleThreadScheduledExecutor, messagingPushPayload.getImageUrl(), DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS).join();
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
        if (cacheResult == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to download the rich media. A text only notification will be displayed.", new Object[0]);
            return builder;
        }
        setNotificationBigPicture(builder, cacheResult);
        return builder;
    }

    private static void setNotificationBigPicture(NotificationCompat.Builder builder, CacheResult cacheResult) {
        Uri cachedRichMediaFileUri = MessagingPushUtils.getCachedRichMediaFileUri(cacheResult);
        if (cachedRichMediaFileUri == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to find cached rich media, uri not built.", new Object[0]);
            return;
        }
        NotificationCompat.BigPictureStyle bigPictureStyle = new NotificationCompat.BigPictureStyle();
        bigPictureStyle.ColorUtils(Icon.createWithContentUri(cachedRichMediaFileUri));
        builder.ColorUtilsCompanion(bigPictureStyle);
    }

    private static void setNotificationClickAction(NotificationCompat.Builder builder, MessagingPushPayload messagingPushPayload, Context context) {
        PendingIntent pendingIntentCreatePendingIntent;
        if (messagingPushPayload.getActionType() == MessagingPushPayload.ActionType.DEEPLINK || messagingPushPayload.getActionType() == MessagingPushPayload.ActionType.WEBURL) {
            pendingIntentCreatePendingIntent = createPendingIntent(messagingPushPayload, context, "Notification Opened", messagingPushPayload.getActionUri(), null);
        } else {
            pendingIntentCreatePendingIntent = createPendingIntent(messagingPushPayload, context, "Notification Opened", null, null);
        }
        builder.ColorUtilsCompanion(pendingIntentCreatePendingIntent);
    }

    private static void setVisibility(NotificationCompat.Builder builder, MessagingPushPayload messagingPushPayload) {
        int notificationVisibility = messagingPushPayload.getNotificationVisibility();
        if (notificationVisibility == -1) {
            builder.Messages_gKt(-1);
            return;
        }
        if (notificationVisibility == 0) {
            builder.Messages_gKt(0);
        } else if (notificationVisibility == 1) {
            builder.Messages_gKt(1);
        } else {
            builder.Messages_gKt(0);
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Invalid visibility value received from the payload. Using the default visibility value.", new Object[0]);
        }
    }

    private static void addActionButtons(NotificationCompat.Builder builder, MessagingPushPayload messagingPushPayload, Context context) {
        PendingIntent pendingIntentCreatePendingIntent;
        List<MessagingPushPayload.ActionButton> actionButtons = messagingPushPayload.getActionButtons();
        if (actionButtons == null || actionButtons.isEmpty()) {
            return;
        }
        for (MessagingPushPayload.ActionButton actionButton : actionButtons) {
            if (actionButton.getType() == MessagingPushPayload.ActionType.DEEPLINK || actionButton.getType() == MessagingPushPayload.ActionType.WEBURL) {
                pendingIntentCreatePendingIntent = createPendingIntent(messagingPushPayload, context, "Notification Button Clicked", actionButton.getLink(), actionButton.getLabel());
            } else {
                pendingIntentCreatePendingIntent = createPendingIntent(messagingPushPayload, context, "Notification Button Clicked", null, actionButton.getLabel());
            }
            builder.FlutterError(0, actionButton.getLabel(), pendingIntentCreatePendingIntent);
        }
    }

    private static PendingIntent createPendingIntent(MessagingPushPayload messagingPushPayload, Context context, String str, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.setClass(context.getApplicationContext(), MessagingPushTrackerActivity.class);
        intent.setFlags(536870912);
        addActionDetailsToIntent(intent, str2, str3);
        addPushPayloadToIntent(intent, messagingPushPayload);
        Messaging.addPushTrackingDetails(intent, messagingPushPayload.getMessageId(), messagingPushPayload.getData());
        return TaskStackBuilder.create(context).addNextIntentWithParentStack(intent).getPendingIntent(new Random().nextInt(), 201326592);
    }

    private static void setNotificationDeleteAction(NotificationCompat.Builder builder, MessagingPushPayload messagingPushPayload, Context context) {
        Intent intent = new Intent(context, (Class<?>) NotificationInteractionReceiver.class);
        intent.setAction("Notification Dismissed");
        Messaging.addPushTrackingDetails(intent, messagingPushPayload.getMessageId(), messagingPushPayload.getData());
        builder.IsEnabledMessage(PendingIntent.getBroadcast(context, new Random().nextInt(), intent, 201326592));
    }

    private static void addActionDetailsToIntent(Intent intent, String str, String str2) {
        if (!StringUtils.isNullOrEmpty(str)) {
            intent.putExtra("actionUri", str);
        }
        if (StringUtils.isNullOrEmpty(str2)) {
            return;
        }
        intent.putExtra("actionId", str2);
    }

    private static void addPushPayloadToIntent(Intent intent, MessagingPushPayload messagingPushPayload) {
        if (intent == null || messagingPushPayload == null) {
            return;
        }
        messagingPushPayload.putDataInExtras(intent);
    }
}
