package androidx.browser.trusted;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class TrustedWebActivityServiceConnectionPool {
    final Map<Uri, ConnectionHolder> ColorUtilsCompanion;

    static class BindToServiceAsyncTask extends AsyncTask<Void, Void, Exception> {
        private final ConnectionHolder ColorUtilsCompanion;
        private final Intent FlutterError;
        private final Context IsEnabledMessage;

        @Override // android.os.AsyncTask
        protected /* synthetic */ Exception doInBackground(Void[] voidArr) {
            return ColorUtilsCompanion();
        }

        @Override // android.os.AsyncTask
        protected /* synthetic */ void onPostExecute(Exception exc) {
            Exception exc2 = exc;
            if (exc2 != null) {
                ConnectionHolder connectionHolder = this.ColorUtilsCompanion;
                Iterator<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> it = connectionHolder.IsEnabledMessageCompanion.iterator();
                while (it.hasNext()) {
                    it.next().FlutterError(exc2);
                }
                connectionHolder.IsEnabledMessageCompanion.clear();
                connectionHolder.IsEnabledMessage.run();
                connectionHolder.FlutterError = 3;
                connectionHolder.ColorUtilsCompanion = exc2;
            }
        }

        private Exception ColorUtilsCompanion() {
            try {
                if (this.IsEnabledMessage.bindService(this.FlutterError, this.ColorUtilsCompanion, 4097)) {
                    return null;
                }
                this.IsEnabledMessage.unbindService(this.ColorUtilsCompanion);
                return new IllegalStateException("Could not bind to the service");
            } catch (SecurityException e) {
                return e;
            }
        }
    }
}
