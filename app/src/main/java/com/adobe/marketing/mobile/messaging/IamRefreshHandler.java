package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.MobileCore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0003R0\u0010\u000e\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/IamRefreshHandler;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/AdobeCallback;", "", "callback", "", "refreshInAppMessages", "(Lcom/adobe/marketing/mobile/AdobeCallback;)V", "requestIamUpdate", "reset", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "callbacks", "Ljava/util/ArrayList;", "updateInProgress", "Z"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IamRefreshHandler {
    public static final IamRefreshHandler INSTANCE = new IamRefreshHandler();
    private static final ArrayList<AdobeCallback<Boolean>> callbacks = new ArrayList<>();
    private static boolean updateInProgress;

    private IamRefreshHandler() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void refreshInAppMessages$default(IamRefreshHandler iamRefreshHandler, AdobeCallback adobeCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            adobeCallback = null;
        }
        iamRefreshHandler.refreshInAppMessages(adobeCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000c A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void refreshInAppMessages(com.adobe.marketing.mobile.AdobeCallback<java.lang.Boolean> r2) {
        /*
            r1 = this;
            java.util.ArrayList<com.adobe.marketing.mobile.AdobeCallback<java.lang.Boolean>> r0 = com.adobe.marketing.mobile.messaging.IamRefreshHandler.callbacks
            monitor-enter(r0)
            if (r2 == 0) goto L8
            r0.add(r2)     // Catch: java.lang.Throwable -> L18
        L8:
            boolean r2 = com.adobe.marketing.mobile.messaging.IamRefreshHandler.updateInProgress     // Catch: java.lang.Throwable -> L18
            if (r2 == 0) goto Le
            monitor-exit(r0)
            return
        Le:
            r2 = 1
            com.adobe.marketing.mobile.messaging.IamRefreshHandler.updateInProgress = r2     // Catch: java.lang.Throwable -> L18
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            r1.requestIamUpdate()
            return
        L18:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.IamRefreshHandler.refreshInAppMessages(com.adobe.marketing.mobile.AdobeCallback):void");
    }

    private final void requestIamUpdate() {
        HashMap map = new HashMap();
        map.put("refreshmessages", Boolean.TRUE);
        Event eventBuild = new Event.Builder("Refresh in-app messages", EventType.MESSAGING, EventSource.REQUEST_CONTENT).setEventData(map).build();
        MessagingExtension.addCompletionHandler(new CompletionHandler(eventBuild.getUniqueIdentifier(), new AdobeCallback() { // from class: com.adobe.marketing.mobile.messaging.IamRefreshHandler$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                IamRefreshHandler.requestIamUpdate$lambda$2((Boolean) obj);
            }
        }));
        MobileCore.dispatchEvent(eventBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestIamUpdate$lambda$2(Boolean bool) {
        ArrayList arrayList;
        ArrayList<AdobeCallback<Boolean>> arrayList2 = callbacks;
        synchronized (arrayList2) {
            updateInProgress = false;
            arrayList = new ArrayList(arrayList2);
            arrayList2.clear();
            Unit unit = Unit.INSTANCE;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AdobeCallback) it.next()).call(bool);
        }
    }

    public final void reset() {
        ArrayList<AdobeCallback<Boolean>> arrayList = callbacks;
        synchronized (arrayList) {
            arrayList.clear();
            updateInProgress = false;
            Unit unit = Unit.INSTANCE;
        }
    }
}
