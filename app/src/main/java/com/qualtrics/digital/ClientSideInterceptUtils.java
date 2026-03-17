package com.qualtrics.digital;

import android.content.Context;
import com.dynatrace.android.agent.Global;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public class ClientSideInterceptUtils {
    private static ClientSideInterceptUtils m;
    q j;
    String k;
    Properties a = Qualtrics.instance().properties;
    SDKUtils b = SDKUtils.b();
    ClientCallbackUtils c = ClientCallbackUtils.d();
    private ArrayList d = new ArrayList();
    Map e = new HashMap();
    Set f = new HashSet();
    Map h = new HashMap();
    Map g = new HashMap();
    Map i = new HashMap();
    Map l = new HashMap();

    class a implements IQualtricsInitializationCallback {
        final /* synthetic */ Map a;
        final /* synthetic */ ClientSideIntercept b;

        a(Map map, ClientSideIntercept clientSideIntercept) {
            this.a = map;
            this.b = clientSideIntercept;
        }

        @Override // com.qualtrics.digital.IQualtricsInitializationCallback
        public void run(InitializationResult initializationResult) {
            this.a.put(this.b.InterceptID, initializationResult);
            ClientSideInterceptUtils clientSideInterceptUtils = ClientSideInterceptUtils.this;
            clientSideInterceptUtils.c.a(this.a, clientSideInterceptUtils.e);
        }
    }

    class c implements Callback {
        final /* synthetic */ String a;
        final /* synthetic */ CSTActionSet b;

        c(String str, CSTActionSet cSTActionSet) {
            this.a = str;
            this.b = cSTActionSet;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            ClientSideInterceptUtils.this.i.put(this.a, new TargetingResult(TargetingResultStatus.error, null, new Exception("Failed to load creative definition, network request failed"), this.a, null, null, null));
            ClientSideInterceptUtils clientSideInterceptUtils = ClientSideInterceptUtils.this;
            clientSideInterceptUtils.c.c(clientSideInterceptUtils.i);
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            Creative decodedCreativeDefinition = DecoderUtils.getDecodedCreativeDefinition(response);
            if (decodedCreativeDefinition == null) {
                Exception exc = new Exception("Failed to load creative definition, creative JSON contains invalid type");
                ClientSideInterceptUtils.this.a("Failed to load creative definition, creative JSON contains invalid type", this.a, exc);
                ClientSideInterceptUtils.this.i.put(this.a, new TargetingResult(TargetingResultStatus.error, null, exc, this.a, null, null, null));
                return;
            }
            ClientSideInterceptUtils.this.a(this.a, this.b.ActionSetID, decodedCreativeDefinition);
            if (((ActionSet) ClientSideInterceptUtils.this.h.get(this.a)) == null) {
                Exception exc2 = new Exception("Evaluation was called on intercept before intercept was done loading");
                ClientSideInterceptUtils.this.a("Evaluation was called on intercept before intercept was done loading", this.a, exc2);
                ClientSideInterceptUtils.this.i.put(this.a, new TargetingResult(TargetingResultStatus.error, null, exc2, this.a, null, null, null));
                return;
            }
            TargetingResultStatus targetingResultStatus = TargetingResultStatus.passed;
            String targetUrl = ((ActionSet) ClientSideInterceptUtils.this.h.get(this.a)).getTargetUrl();
            String str = this.a;
            CSTActionSet cSTActionSet = this.b;
            CSTCreative cSTCreative = cSTActionSet.Creative;
            ClientSideInterceptUtils.this.i.put(this.a, new TargetingResult(targetingResultStatus, targetUrl, null, str, cSTCreative.ID, cSTActionSet.ActionSetID, AbstractC0375d.a(cSTCreative.Type)));
            ClientSideInterceptUtils clientSideInterceptUtils = ClientSideInterceptUtils.this;
            clientSideInterceptUtils.c.c(clientSideInterceptUtils.i);
        }
    }

    ClientSideInterceptUtils() {
    }

    void b() {
        this.e.clear();
        HashMap map = new HashMap();
        this.c.c(this.d.size());
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ClientSideIntercept clientSideIntercept = (ClientSideIntercept) obj;
            a(clientSideIntercept, new a(map, clientSideIntercept));
        }
    }

    Map d() {
        HashMap map = new HashMap();
        for (String str : this.h.keySet()) {
            ActionSet actionSet = (ActionSet) this.h.get(str);
            if (actionSet.mCreative.getCreativeType() != CreativeType.MobileNotification) {
                map.put(str, actionSet);
            }
        }
        return map;
    }

    Map e() {
        HashMap map = new HashMap();
        for (String str : this.h.keySet()) {
            ActionSet actionSet = (ActionSet) this.h.get(str);
            if (actionSet.mCreative.getCreativeType() == CreativeType.MobileNotification) {
                map.put(str, actionSet);
            }
        }
        return map;
    }

    public void fetchCreativeDefinition(String str) {
        CSTActionSet cSTActionSet = (CSTActionSet) this.g.get(str);
        c cVar = new c(str, cSTActionSet);
        try {
            this.b.a(cSTActionSet.Creative.ID, Integer.parseInt(cSTActionSet.Creative.Revision), str, cVar);
        } catch (Exception unused) {
            Exception exc = new Exception("Action set revision not parsable");
            a("Action set revision not parsable", str, exc);
            this.i.put(str, new TargetingResult(TargetingResultStatus.error, null, exc, str, null, null, null));
        }
    }

    public String getQTouchpoint(String str) {
        K k = (K) this.l.get(str);
        if (k == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(k.a);
        sb.append(Global.UNDERSCORE);
        sb.append(k.b);
        sb.append(Global.UNDERSCORE);
        sb.append(k.c);
        return sb.toString();
    }

    static ClientSideInterceptUtils f() {
        if (m == null) {
            m = new ClientSideInterceptUtils();
        }
        return m;
    }

    void c() {
        this.f.clear();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ClientSideIntercept clientSideIntercept = (ClientSideIntercept) obj;
            if (clientSideIntercept.ContactFrequencyRulesEnabled.booleanValue()) {
                this.f.add(clientSideIntercept.InterceptID);
            }
        }
    }

    void a(ClientSideIntercept clientSideIntercept, IQualtricsInitializationCallback iQualtricsInitializationCallback) {
        if (!clientSideIntercept.Active.booleanValue()) {
            iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Qualtrics: Intercept is inactive"));
            return;
        }
        try {
            int i = Integer.parseInt(clientSideIntercept.InterceptRevision);
            this.b.a(clientSideIntercept.InterceptID, i, new b(clientSideIntercept, iQualtricsInitializationCallback));
        } catch (Exception e) {
            a("Unable to parse intercept revision", clientSideIntercept.InterceptID, e);
            iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Qualtrics: Error parsing revision for intercept"));
        }
    }

    ClientSideIntercept b(String str) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ClientSideIntercept clientSideIntercept = (ClientSideIntercept) obj;
            if (clientSideIntercept.InterceptID.equals(str)) {
                return clientSideIntercept;
            }
        }
        return null;
    }

    boolean b(Context context, int i, boolean z) {
        Map mapE = e();
        int i2 = 0;
        if (mapE.isEmpty()) {
            return false;
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        boolean z2 = false;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = ((ClientSideIntercept) obj).InterceptID;
            if (mapE.containsKey(str) && a(context, str, i, z)) {
                z2 = true;
            }
        }
        return z2;
    }

    boolean a(String str, String str2) {
        try {
            double d = Double.parseDouble(str);
            long jA = this.a.a(str2);
            return jA != Long.MAX_VALUE && jA + ((long) ((((d * 24.0d) * 60.0d) * 60.0d) * 1000.0d)) > System.currentTimeMillis();
        } catch (Exception e) {
            a(String.format("Encountered error while parsing PRD: %s intercept:%s", str, str2), str2, e);
            return true;
        }
    }

    boolean a(final s sVar) {
        this.h.clear();
        this.g.clear();
        this.i.clear();
        int i = 0;
        if (this.d.isEmpty()) {
            this.i.put("Error", new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, no initialized intercept found")));
            this.c.a(this.i);
            return false;
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a(((ClientSideIntercept) obj).InterceptID);
        }
        if (this.g.isEmpty()) {
            return true;
        }
        if (sVar != null) {
            final HashMap map = new HashMap();
            for (String str : this.g.keySet()) {
                map.put(str, ((CSTActionSet) this.g.get(str)).ActionSetID);
            }
            a(new q() { // from class: com.qualtrics.digital.ClientSideInterceptUtils$$ExternalSyntheticLambda0
                @Override // com.qualtrics.digital.q
                public final void run() {
                    sVar.run(map);
                }
            });
            sVar.run(map);
        } else {
            HashMap map2 = new HashMap();
            for (String str2 : this.g.keySet()) {
                map2.put(str2, Boolean.TRUE);
                fetchCreativeDefinition(str2);
            }
        }
        return true;
    }

    boolean a(String str, final s sVar) {
        this.h.clear();
        this.g.clear();
        this.i.clear();
        if (this.d.isEmpty()) {
            this.c.a(new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, no initialized intercept found")));
            return false;
        }
        a(str);
        if (!this.g.containsKey(str)) {
            return true;
        }
        if (sVar != null) {
            final HashMap map = new HashMap();
            map.put(str, ((CSTActionSet) this.g.get(str)).ActionSetID);
            a(new q() { // from class: com.qualtrics.digital.ClientSideInterceptUtils$$ExternalSyntheticLambda2
                @Override // com.qualtrics.digital.q
                public final void run() {
                    sVar.run(map);
                }
            });
            sVar.run(map);
        } else {
            fetchCreativeDefinition(str);
        }
        return true;
    }

    void a(final String str) {
        IQualtricsCallback iQualtricsCallback = new IQualtricsCallback() { // from class: com.qualtrics.digital.ClientSideInterceptUtils$$ExternalSyntheticLambda1
            @Override // com.qualtrics.digital.IQualtricsCallback
            public final void run(TargetingResult targetingResult) {
                this.f$0.a(str, targetingResult);
            }
        };
        ClientSideIntercept clientSideInterceptB = b(str);
        if (clientSideInterceptB == null) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, intercept does not exist or has not been loaded yet"), str, null, null, null));
            return;
        }
        if (!clientSideInterceptB.Active.booleanValue()) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.inactive, null, null, str, null, null, null));
            return;
        }
        if (a(clientSideInterceptB.PreventRepeatedDisplay, clientSideInterceptB.InterceptID)) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.multipleDisplayPrevented, null, null, str, null, null, null));
            return;
        }
        if (!clientSideInterceptB.LogicTree.evaluate()) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.failedLogic, null, null, str, null, null, null));
            return;
        }
        CSTActionSet cSTActionSetA = a(clientSideInterceptB);
        if (cSTActionSetA == null) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.failedLogic, null, null, str, null, null, null));
            return;
        }
        this.g.put(str, cSTActionSetA);
        if (clientSideInterceptB.ContactID == null || clientSideInterceptB.DirectoryID == null) {
            return;
        }
        K k = new K();
        try {
            k.a = HashingUtils.getGuid("DXD_");
            k.b = clientSideInterceptB.ContactID;
            k.c = clientSideInterceptB.DirectoryID;
            k.d = cSTActionSetA.SurveyID;
            this.l.put(str, k);
        } catch (NoSuchAlgorithmException unused) {
            B.a("XMD Error - no such hashing algorithm");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, TargetingResult targetingResult) {
        this.i.put(str, targetingResult);
        this.c.c(this.i);
    }

    boolean a() {
        return !this.f.isEmpty();
    }

    CSTActionSet a(ClientSideIntercept clientSideIntercept) {
        ArrayList<CSTActionSet> arrayList = clientSideIntercept.ActionSets;
        if (clientSideIntercept.RandomizedActionSets.booleanValue()) {
            Collections.shuffle(arrayList);
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            CSTActionSet cSTActionSet = arrayList.get(i);
            i++;
            CSTActionSet cSTActionSet2 = cSTActionSet;
            if (cSTActionSet2.LogicTree.evaluate()) {
                return cSTActionSet2;
            }
        }
        return null;
    }

    void a(String str, String str2, Creative creative) {
        InterceptDefinition interceptDefinition = (InterceptDefinition) this.e.get(str);
        if (interceptDefinition != null) {
            ArrayList<ActionSet> arrayList = interceptDefinition.ActionSets;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ActionSet actionSet = arrayList.get(i);
                i++;
                ActionSet actionSet2 = actionSet;
                if (actionSet2.ID.equals(str2)) {
                    actionSet2.InterceptID = str;
                    actionSet2.mCreative = creative;
                    actionSet2.mSurveyBaseUrl = interceptDefinition.getSurveyBaseUrl();
                    this.h.put(str, actionSet2);
                    return;
                }
            }
        }
    }

    boolean a(Context context, int i, boolean z) {
        String str;
        if (new HashSet(this.h.keySet()).isEmpty()) {
            return false;
        }
        boolean zB = b(context, i, z);
        Map mapD = d();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                str = null;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            str = ((ClientSideIntercept) obj).InterceptID;
            if (mapD.containsKey(str)) {
                break;
            }
        }
        boolean zA = str != null ? a(context, str, i, z) : false;
        this.h.clear();
        return zB || zA;
    }

    boolean a(Context context, String str, int i, boolean z) {
        ActionSet actionSet = (ActionSet) this.h.get(str);
        if (actionSet == null) {
            return false;
        }
        boolean zDisplay = actionSet.display(context, i, z);
        this.h.remove(str);
        Qualtrics.instance().properties.setLastDisplayTimeForIntercept(str);
        return zDisplay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, Throwable th) {
        this.b.a(String.format("%s interceptId:%s", str, str2), th);
    }

    class b implements Callback {
        final /* synthetic */ ClientSideIntercept a;
        final /* synthetic */ IQualtricsInitializationCallback b;

        b(ClientSideIntercept clientSideIntercept, IQualtricsInitializationCallback iQualtricsInitializationCallback) {
            this.a = clientSideIntercept;
            this.b = iQualtricsInitializationCallback;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            this.b.run(new InitializationResult(Boolean.FALSE, "Qualtrics: Error loading intercept"));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            try {
                InterceptDefinition interceptDefinition = ((Intercept) response.body).getInterceptDefinition();
                interceptDefinition.setSurveyBaseUrl(ClientSideInterceptUtils.this.k);
                ClientSideInterceptUtils.this.e.put(this.a.InterceptID, interceptDefinition);
                this.b.run(new InitializationResult(Boolean.TRUE, "Qualtrics: Intercept has been loaded"));
            } catch (Exception e) {
                ClientSideInterceptUtils.this.a("Unable to decode intercept definition", this.a.InterceptID, e);
                this.b.run(new InitializationResult(Boolean.FALSE, "Qualtrics: Error loading intercept"));
            }
        }
    }

    void c(String str) {
        this.k = str;
    }

    void a(ArrayList arrayList) {
        this.d = arrayList;
    }

    void a(q qVar) {
        this.j = qVar;
    }
}
