package io.flutter.plugins;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.NativeRealtimeConnectionPlugin;
import br.com.xpi.plugins.chartiq_plugin.ChartiqPlugin;
import br.com.xpi.xpscreenshot_block.XPScreenshotBlockPlugin;
import br.com.xpinc.device_info.DeviceInfoPlugin;
import br.com.xpinc.device_manager.DeviceManagerPlugin;
import br.com.xpinc.flutter.secure_storage.SecureStoragePlugin;
import br.com.xpinc.plugin.app_links.AppLinksPlugin;
import br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin;
import br.com.xpinc.plugin.device_network.DeviceNetworkPlugin;
import br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin;
import br.com.xpinc.plugin.facetec.FacetecPlugin;
import br.com.xpinc.plugin.heartbeat_plugin.HeartbeatPlugin;
import br.com.xpinc.plugin.huiyan.HuiyanPlugin;
import br.com.xpinc.plugin.native_cache.NativeCachePlugin;
import br.com.xpinc.plugin.open_settings.OpenSettingsPlugin;
import br.com.xpinc.plugin.package_info.PackageInfoPlugin;
import br.com.xpinc.plugin.permission_handler.PermissionHandlerPlugin;
import br.com.xpinc.plugin.tencent.TencentPlugin;
import br.com.xpinc.plugin.xpcipher.XpcipherPlugin;
import br.com.xpinc.plugin.xpscanner.XPScannerPlugin;
import br.com.xpinc.plugin.xpshareimage.XpsharePlugin;
import br.com.xpinc.xp.local.auth.XpLocalAuthPlugin;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin;
import com.adobe.marketing.mobile.flutter.flutter_aepedge.FlutterAEPEdgePlugin;
import com.adobe.marketing.mobile.flutter.flutter_aepedgebridge.FlutterAEPEdgeBridgePlugin;
import com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin;
import com.adobe.marketing.mobile.flutter.flutter_aepuserprofile.FlutterAEPUserProfilePlugin;
import com.appsamurai.storyly.storyly_flutter.StorylyFlutterPlugin;
import com.baseflow.geolocator.GeolocatorPlugin;
import com.dynatrace.android.agent.DynatraceFlutterPlugin;
import com.javih.add_2_calendar.Add2CalendarPlugin;
import com.jrai.flutter_keyboard_visibility.FlutterKeyboardVisibilityPlugin;
import com.llfbandit.record.RecordPlugin;
import com.mr.flutter.plugin.filepicker.FilePickerPlugin;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin;
import com.ryanheise.audio_session.AudioSessionPlugin;
import com.ryanheise.just_audio.JustAudioPlugin;
import com.tekartik.sqflite.SqflitePlugin;
import dev.fluttercommunity.plus.share.SharePlusPlugin;
import dev.fluttercommunity.plus.wakelock.WakelockPlusPlugin;
import eu.simonbinder.sqlite3_flutter_libs.Sqlite3FlutterLibsPlugin;
import io.endigo.plugins.pdfviewflutter.PDFViewFlutterPlugin;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugins.camera.CameraPlugin;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.firebaseremoteconfig.FirebaseRemoteConfigPlugin;
import io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin;
import io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin;
import io.flutter.plugins.googlemaps.GoogleMapsPlugin;
import io.flutter.plugins.imagepicker.ImagePickerPlugin;
import io.flutter.plugins.pathprovider.PathProviderPlugin;
import io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin;
import io.flutter.plugins.urllauncher.UrlLauncherPlugin;
import io.flutter.plugins.videoplayer.VideoPlayerPlugin;
import io.flutter.plugins.webviewflutter.WebViewFlutterPlugin;

/* JADX INFO: loaded from: classes5.dex */
public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(FlutterEngine flutterEngine) {
        try {
            flutterEngine.getPlugins().add(new Add2CalendarPlugin());
        } catch (Exception e) {
            Log.e(TAG, "Error registering plugin add_2_calendar, com.javih.add_2_calendar.Add2CalendarPlugin", e);
        }
        try {
            flutterEngine.getPlugins().add(new AppLinksPlugin());
        } catch (Exception e2) {
            Log.e(TAG, "Error registering plugin app_links, br.com.xpinc.plugin.app_links.AppLinksPlugin", e2);
        }
        try {
            flutterEngine.getPlugins().add(new AppsflyerPlugin());
        } catch (Exception e3) {
            Log.e(TAG, "Error registering plugin appsflyer_plugin, br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin", e3);
        }
        try {
            flutterEngine.getPlugins().add(new AudioSessionPlugin());
        } catch (Exception e4) {
            Log.e(TAG, "Error registering plugin audio_session, com.ryanheise.audio_session.AudioSessionPlugin", e4);
        }
        try {
            flutterEngine.getPlugins().add(new CameraPlugin());
        } catch (Exception e5) {
            Log.e(TAG, "Error registering plugin camera_android, io.flutter.plugins.camera.CameraPlugin", e5);
        }
        try {
            flutterEngine.getPlugins().add(new ChartiqPlugin());
        } catch (Exception e6) {
            Log.e(TAG, "Error registering plugin chartiq_plugin, br.com.xpi.plugins.chartiq_plugin.ChartiqPlugin", e6);
        }
        try {
            flutterEngine.getPlugins().add(new DeviceInfoPlugin());
        } catch (Exception e7) {
            Log.e(TAG, "Error registering plugin device_info, br.com.xpinc.device_info.DeviceInfoPlugin", e7);
        }
        try {
            flutterEngine.getPlugins().add(new DeviceManagerPlugin());
        } catch (Exception e8) {
            Log.e(TAG, "Error registering plugin device_manager, br.com.xpinc.device_manager.DeviceManagerPlugin", e8);
        }
        try {
            flutterEngine.getPlugins().add(new DeviceNetworkPlugin());
        } catch (Exception e9) {
            Log.e(TAG, "Error registering plugin device_network, br.com.xpinc.plugin.device_network.DeviceNetworkPlugin", e9);
        }
        try {
            flutterEngine.getPlugins().add(new DigitalWalletPlugin());
        } catch (Exception e10) {
            Log.e(TAG, "Error registering plugin digital_wallet, br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin", e10);
        }
        try {
            flutterEngine.getPlugins().add(new DynatraceFlutterPlugin());
        } catch (Exception e11) {
            Log.e(TAG, "Error registering plugin dynatrace_flutter_plugin, com.dynatrace.android.agent.DynatraceFlutterPlugin", e11);
        }
        try {
            flutterEngine.getPlugins().add(new FacetecPlugin());
        } catch (Exception e12) {
            Log.e(TAG, "Error registering plugin facetec, br.com.xpinc.plugin.facetec.FacetecPlugin", e12);
        }
        try {
            flutterEngine.getPlugins().add(new FilePickerPlugin());
        } catch (Exception e13) {
            Log.e(TAG, "Error registering plugin file_picker, com.mr.flutter.plugin.filepicker.FilePickerPlugin", e13);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterFirebaseAnalyticsPlugin());
        } catch (Exception e14) {
            Log.e(TAG, "Error registering plugin firebase_analytics, io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin", e14);
        }
        try {
            flutterEngine.getPlugins().add(new FirebaseInstallationsPlugin());
        } catch (Exception e15) {
            Log.e(TAG, "Error registering plugin firebase_app_installations, io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin", e15);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterFirebaseCorePlugin());
        } catch (Exception e16) {
            Log.e(TAG, "Error registering plugin firebase_core, io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin", e16);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterFirebaseCrashlyticsPlugin());
        } catch (Exception e17) {
            Log.e(TAG, "Error registering plugin firebase_crashlytics, io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin", e17);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterFirebaseMessagingPlugin());
        } catch (Exception e18) {
            Log.e(TAG, "Error registering plugin firebase_messaging, io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin", e18);
        }
        try {
            flutterEngine.getPlugins().add(new FirebaseRemoteConfigPlugin());
        } catch (Exception e19) {
            Log.e(TAG, "Error registering plugin firebase_remote_config, io.flutter.plugins.firebase.firebaseremoteconfig.FirebaseRemoteConfigPlugin", e19);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAEPCorePlugin());
        } catch (Exception e20) {
            Log.e(TAG, "Error registering plugin flutter_aepcore, com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin", e20);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAEPEdgePlugin());
        } catch (Exception e21) {
            Log.e(TAG, "Error registering plugin flutter_aepedge, com.adobe.marketing.mobile.flutter.flutter_aepedge.FlutterAEPEdgePlugin", e21);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAEPEdgeBridgePlugin());
        } catch (Exception e22) {
            Log.e(TAG, "Error registering plugin flutter_aepedgebridge, com.adobe.marketing.mobile.flutter.flutter_aepedgebridge.FlutterAEPEdgeBridgePlugin", e22);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAEPEdgeIdentityPlugin());
        } catch (Exception e23) {
            Log.e(TAG, "Error registering plugin flutter_aepedgeidentity, com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin", e23);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAEPUserProfilePlugin());
        } catch (Exception e24) {
            Log.e(TAG, "Error registering plugin flutter_aepuserprofile, com.adobe.marketing.mobile.flutter.flutter_aepuserprofile.FlutterAEPUserProfilePlugin", e24);
        }
        try {
            flutterEngine.getPlugins().add(new InAppWebViewFlutterPlugin());
        } catch (Exception e25) {
            Log.e(TAG, "Error registering plugin flutter_inappwebview_android, com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin", e25);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterKeyboardVisibilityPlugin());
        } catch (Exception e26) {
            Log.e(TAG, "Error registering plugin flutter_keyboard_visibility, com.jrai.flutter_keyboard_visibility.FlutterKeyboardVisibilityPlugin", e26);
        }
        try {
            flutterEngine.getPlugins().add(new PDFViewFlutterPlugin());
        } catch (Exception e27) {
            Log.e(TAG, "Error registering plugin flutter_pdfview, io.endigo.plugins.pdfviewflutter.PDFViewFlutterPlugin", e27);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAndroidLifecyclePlugin());
        } catch (Exception e28) {
            Log.e(TAG, "Error registering plugin flutter_plugin_android_lifecycle, io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin", e28);
        }
        try {
            flutterEngine.getPlugins().add(new GeolocatorPlugin());
        } catch (Exception e29) {
            Log.e(TAG, "Error registering plugin geolocator_android, com.baseflow.geolocator.GeolocatorPlugin", e29);
        }
        try {
            flutterEngine.getPlugins().add(new GoogleMapsPlugin());
        } catch (Exception e30) {
            Log.e(TAG, "Error registering plugin google_maps_flutter_android, io.flutter.plugins.googlemaps.GoogleMapsPlugin", e30);
        }
        try {
            flutterEngine.getPlugins().add(new HeartbeatPlugin());
        } catch (Exception e31) {
            Log.e(TAG, "Error registering plugin heartbeat_plugin, br.com.xpinc.plugin.heartbeat_plugin.HeartbeatPlugin", e31);
        }
        try {
            flutterEngine.getPlugins().add(new HuiyanPlugin());
        } catch (Exception e32) {
            Log.e(TAG, "Error registering plugin huiyan, br.com.xpinc.plugin.huiyan.HuiyanPlugin", e32);
        }
        try {
            flutterEngine.getPlugins().add(new ImagePickerPlugin());
        } catch (Exception e33) {
            Log.e(TAG, "Error registering plugin image_picker_android, io.flutter.plugins.imagepicker.ImagePickerPlugin", e33);
        }
        try {
            flutterEngine.getPlugins().add(new JustAudioPlugin());
        } catch (Exception e34) {
            Log.e(TAG, "Error registering plugin just_audio, com.ryanheise.just_audio.JustAudioPlugin", e34);
        }
        try {
            flutterEngine.getPlugins().add(new NativeCachePlugin());
        } catch (Exception e35) {
            Log.e(TAG, "Error registering plugin native_cache, br.com.xpinc.plugin.native_cache.NativeCachePlugin", e35);
        }
        try {
            flutterEngine.getPlugins().add(new NativeRealtimeConnectionPlugin());
        } catch (Exception e36) {
            Log.e(TAG, "Error registering plugin native_realtime_connection, br.com.xpi.nativerealtimeconnection.native_realtime_connection.NativeRealtimeConnectionPlugin", e36);
        }
        try {
            flutterEngine.getPlugins().add(new OpenSettingsPlugin());
        } catch (Exception e37) {
            Log.e(TAG, "Error registering plugin open_settings, br.com.xpinc.plugin.open_settings.OpenSettingsPlugin", e37);
        }
        try {
            flutterEngine.getPlugins().add(new PackageInfoPlugin());
        } catch (Exception e38) {
            Log.e(TAG, "Error registering plugin package_info, br.com.xpinc.plugin.package_info.PackageInfoPlugin", e38);
        }
        try {
            flutterEngine.getPlugins().add(new dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin());
        } catch (Exception e39) {
            Log.e(TAG, "Error registering plugin package_info_plus, dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin", e39);
        }
        try {
            flutterEngine.getPlugins().add(new PathProviderPlugin());
        } catch (Exception e40) {
            Log.e(TAG, "Error registering plugin path_provider_android, io.flutter.plugins.pathprovider.PathProviderPlugin", e40);
        }
        try {
            flutterEngine.getPlugins().add(new PermissionHandlerPlugin());
        } catch (Exception e41) {
            Log.e(TAG, "Error registering plugin permission_handler, br.com.xpinc.plugin.permission_handler.PermissionHandlerPlugin", e41);
        }
        try {
            flutterEngine.getPlugins().add(new QualtricsDigitalFlutterPlugin());
        } catch (Exception e42) {
            Log.e(TAG, "Error registering plugin qualtrics_digital_flutter_plugin, com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin", e42);
        }
        try {
            flutterEngine.getPlugins().add(new RecordPlugin());
        } catch (Exception e43) {
            Log.e(TAG, "Error registering plugin record, com.llfbandit.record.RecordPlugin", e43);
        }
        try {
            flutterEngine.getPlugins().add(new SecureStoragePlugin());
        } catch (Exception e44) {
            Log.e(TAG, "Error registering plugin secure_storage, br.com.xpinc.flutter.secure_storage.SecureStoragePlugin", e44);
        }
        try {
            flutterEngine.getPlugins().add(new SharePlusPlugin());
        } catch (Exception e45) {
            Log.e(TAG, "Error registering plugin share_plus, dev.fluttercommunity.plus.share.SharePlusPlugin", e45);
        }
        try {
            flutterEngine.getPlugins().add(new SharedPreferencesPlugin());
        } catch (Exception e46) {
            Log.e(TAG, "Error registering plugin shared_preferences_android, io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", e46);
        }
        try {
            flutterEngine.getPlugins().add(new SqflitePlugin());
        } catch (Exception e47) {
            Log.e(TAG, "Error registering plugin sqflite_android, com.tekartik.sqflite.SqflitePlugin", e47);
        }
        try {
            flutterEngine.getPlugins().add(new Sqlite3FlutterLibsPlugin());
        } catch (Exception e48) {
            Log.e(TAG, "Error registering plugin sqlite3_flutter_libs, eu.simonbinder.sqlite3_flutter_libs.Sqlite3FlutterLibsPlugin", e48);
        }
        try {
            flutterEngine.getPlugins().add(new StorylyFlutterPlugin());
        } catch (Exception e49) {
            Log.e(TAG, "Error registering plugin storyly_flutter, com.appsamurai.storyly.storyly_flutter.StorylyFlutterPlugin", e49);
        }
        try {
            flutterEngine.getPlugins().add(new TencentPlugin());
        } catch (Exception e50) {
            Log.e(TAG, "Error registering plugin tencent, br.com.xpinc.plugin.tencent.TencentPlugin", e50);
        }
        try {
            flutterEngine.getPlugins().add(new UrlLauncherPlugin());
        } catch (Exception e51) {
            Log.e(TAG, "Error registering plugin url_launcher_android, io.flutter.plugins.urllauncher.UrlLauncherPlugin", e51);
        }
        try {
            flutterEngine.getPlugins().add(new VideoPlayerPlugin());
        } catch (Exception e52) {
            Log.e(TAG, "Error registering plugin video_player_android, io.flutter.plugins.videoplayer.VideoPlayerPlugin", e52);
        }
        try {
            flutterEngine.getPlugins().add(new WakelockPlusPlugin());
        } catch (Exception e53) {
            Log.e(TAG, "Error registering plugin wakelock_plus, dev.fluttercommunity.plus.wakelock.WakelockPlusPlugin", e53);
        }
        try {
            flutterEngine.getPlugins().add(new WebViewFlutterPlugin());
        } catch (Exception e54) {
            Log.e(TAG, "Error registering plugin webview_flutter_android, io.flutter.plugins.webviewflutter.WebViewFlutterPlugin", e54);
        }
        try {
            flutterEngine.getPlugins().add(new XpLocalAuthPlugin());
        } catch (Exception e55) {
            Log.e(TAG, "Error registering plugin xp_local_auth, br.com.xpinc.xp.local.auth.XpLocalAuthPlugin", e55);
        }
        try {
            flutterEngine.getPlugins().add(new XpcipherPlugin());
        } catch (Exception e56) {
            Log.e(TAG, "Error registering plugin xpcipher, br.com.xpinc.plugin.xpcipher.XpcipherPlugin", e56);
        }
        try {
            flutterEngine.getPlugins().add(new XPScannerPlugin());
        } catch (Exception e57) {
            Log.e(TAG, "Error registering plugin xpscanner, br.com.xpinc.plugin.xpscanner.XPScannerPlugin", e57);
        }
        try {
            flutterEngine.getPlugins().add(new XPScreenshotBlockPlugin());
        } catch (Exception e58) {
            Log.e(TAG, "Error registering plugin xpscreenshot_block, br.com.xpi.xpscreenshot_block.XPScreenshotBlockPlugin", e58);
        }
        try {
            flutterEngine.getPlugins().add(new XpsharePlugin());
        } catch (Exception e59) {
            Log.e(TAG, "Error registering plugin xpshareimage, br.com.xpinc.plugin.xpshareimage.XpsharePlugin", e59);
        }
    }
}
