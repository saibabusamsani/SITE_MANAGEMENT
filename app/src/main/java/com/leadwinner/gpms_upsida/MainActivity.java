package com.leadwinner.gpms_upsida;


import static com.leadwinner.gpms_upsida.GPMSApplication.secureScreen;
import static com.leadwinner.gpms_upsida.utils.Utils.updatedFCMToken;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.android.volley.toolbox.ImageLoader;
import com.android.volley.toolbox.NetworkImageView;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import com.google.android.material.navigation.NavigationView;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.UpdateAvailability;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.CameraX.CameraFragmentToActivity;
import com.leadwinner.gpms_upsida.adapters.SummeryListGridAdapter;
import com.leadwinner.gpms_upsida.dao.SchemesDAO;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAO;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.FinancialBidContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.IWATSNEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordsViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.SchemesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.SummeryListEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.fragments.AdminSanctionFargmentTabParent;
import com.leadwinner.gpms_upsida.fragments.AdminSanctionFragmentTabNew;
import com.leadwinner.gpms_upsida.fragments.AdminSanctionTobeCheckedListFragment;
import com.leadwinner.gpms_upsida.fragments.AllWorkStagesFragment;
import com.leadwinner.gpms_upsida.fragments.BOQListFragment;
import com.leadwinner.gpms_upsida.fragments.DocumentsForCommissioner;
import com.leadwinner.gpms_upsida.fragments.DocumentsListFragment;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.fragments.FinancialBiddingListFragment;
import com.leadwinner.gpms_upsida.fragments.FortNightReportFragment;
import com.leadwinner.gpms_upsida.fragments.FragmentDraftsTabParent;
import com.leadwinner.gpms_upsida.fragments.FragmentLogoutDialog;
import com.leadwinner.gpms_upsida.fragments.FragmentOutbox;
import com.leadwinner.gpms_upsida.fragments.FragmentSentItems;
import com.leadwinner.gpms_upsida.fragments.FragmentSetAutoTimeDialog;
import com.leadwinner.gpms_upsida.fragments.FragmentWorksTabParent;
import com.leadwinner.gpms_upsida.fragments.InPrincipleWorkApprovalSanctionListFragment;
import com.leadwinner.gpms_upsida.fragments.InboxFragmentOffline;
import com.leadwinner.gpms_upsida.fragments.InceptionListTabParent;
import com.leadwinner.gpms_upsida.fragments.InternalWorkApprovalListFragment;
import com.leadwinner.gpms_upsida.fragments.LOAGenerateListFragment;
import com.leadwinner.gpms_upsida.fragments.LOAVerifyIssuedListFragment;
import com.leadwinner.gpms_upsida.fragments.LineEstimationsListFragment;
import com.leadwinner.gpms_upsida.fragments.MBookApprovalFragmentKGNew;
import com.leadwinner.gpms_upsida.fragments.MBookApprovalFragmentLastPage;
import com.leadwinner.gpms_upsida.fragments.MBookFormFragmentKGNew;
import com.leadwinner.gpms_upsida.fragments.MBookFormFragmentLastPageNew;
import com.leadwinner.gpms_upsida.fragments.MBookTestCheckViewFragmentNew;
import com.leadwinner.gpms_upsida.fragments.MoreFragment;
import com.leadwinner.gpms_upsida.fragments.MyProfileFragment;
import com.leadwinner.gpms_upsida.fragments.NominationListFragment;
import com.leadwinner.gpms_upsida.fragments.ObservationFilterFragment;
import com.leadwinner.gpms_upsida.fragments.PendingRecordListFragment;
import com.leadwinner.gpms_upsida.fragments.ProcurementsListFragment;
import com.leadwinner.gpms_upsida.fragments.RequisitionListFragmentNew;
import com.leadwinner.gpms_upsida.fragments.SuperAdminDashboardFragment;
import com.leadwinner.gpms_upsida.fragments.TESListFragment;
import com.leadwinner.gpms_upsida.fragments.TechnicalSanctionListFragment;
import com.leadwinner.gpms_upsida.fragments.ULBAnalyticsFragment;
import com.leadwinner.gpms_upsida.fragments.UpdateFragmentDialog;
import com.leadwinner.gpms_upsida.fragments.VisualizationFragment;
import com.leadwinner.gpms_upsida.fragments.WorkOrderListFragment;
import com.leadwinner.gpms_upsida.models.AppVersionName;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.FCMUtils;
import com.leadwinner.gpms_upsida.models.GCMPreferencesUtils;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.ClearCacheUtility;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.CustomTypefaceSpan;
import com.leadwinner.gpms_upsida.utils.CustomVolleyRequestQueue;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.RoundImageView;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.IOException;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * The type Main activity.
 */
public class MainActivity extends CameraActivity implements GoogleApiClient.ConnectionCallbacks,
		GoogleApiClient.OnConnectionFailedListener,
		NavigationView.OnNavigationItemSelectedListener, CameraFragmentToActivity {
	private static final int LOCATION_ENABLED = 200;
	private static final int CONNECTION_FAILURE_RESOLUTION_REQUEST = 98765;
	private static final int UPDATE_REQUEST_CODE = 123;

	/**
	 * The Boq measurements list.
	 */
	public List<BOQMeasurementEntity> boqMeasurementsList;
	/**
	 * The Is filter view.
	 */
	public boolean isFilterView;


	/**
	 * The Is filter applied.
	 */
	public boolean isFilterApplied;

	/**
	 * Is api filter applied boolean.
	 *
	 * @return the boolean
	 */
	public boolean isApiFilterApplied() {
		return isApiFilterApplied;
	}

	/**
	 * Sets api filter applied.
	 *
	 * @param apiFilterApplied the api filter applied
	 */
	public void setApiFilterApplied(boolean apiFilterApplied) {
		isApiFilterApplied = apiFilterApplied;
		Log.e("filterApplied", isFilterApplied + "");
	}

	/**
	 * The Is api filter applied.
	 */
	public boolean isApiFilterApplied;
	/**
	 * The Mbook records list.
	 */
	public List<MBookRecordsViewEntity> mbookRecordsList;
	/**
	 * The Toolbar.
	 */
	public Toolbar toolbar;
	/**
	 * The Dpr form entity list.
	 */
	public List<DPRFormEntity> dprFormEntityList;
	/**
	 * The Drawer.
	 */
	DrawerLayout drawer;
	/**
	 * The M network image view.
	 */
	NetworkImageView mNetworkImageView;
	/**
	 * The Content view.
	 */
	CoordinatorLayout contentView;
	/**
	 * The Employee image.
	 */
	RoundImageView employee_image;
	/**
	 * The Type of cover.
	 */
	int typeOfCover;
	private GoogleApiClient mLocationClient;
	private Fragment fragment;
	private MBookRecordingEntity mBookRecordingEntity;
	private List<MBookRecordingEntity> mbookTestCheckList;
	private Context context;
	private TextView msg_tv;
	private GridView gridView;
	private int currentDay;
	//for new navigationdrawer and tablayout
	private NavigationView navigationView;
	private AlertDialog alertDialog;
	private ImageLoader mImageLoader;
	private String currentVersion, onlineVersion;
	private LoginResponseEntity loginDetails;
	private Typeface font;
	private List<SummeryListEntity> summeryListEntities;
	private HttpHelper netHelper;
	private BroadcastReceiver updateProfileReceiver = new BroadcastReceiver() {
		@Override
		public void onReceive(Context context, Intent intent) {
			if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
				new GetUserProfileTask().execute();
			} else {
				Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
						.show();
			}
		}
	};
	private BroadcastReceiver logoutReceiver = new BroadcastReceiver() {
		@Override
		public void onReceive(Context context, Intent intent) {
			DBUtils.logout(MainActivity.this);
		}
	};
	private String allStagesWorkWincode = "";
	private int pageNo = 1;
	private String folderId = null;
	private int type = 0;
	private boolean isProcurementCreated;
	private String mbookReferenceNumber;
	private int hierarchyLevel;
	private boolean isFinancialBidStageCompleted;
	private boolean isTechnicalEvalutionStageCompleted;
	private boolean isSentForFinancialBidApproval;
	private boolean isSentForTechnicalEvalutionApproval;
	private boolean isSentForNominationApproval;
	private boolean isHasRecallHistory;
	private String referenceNumber;
	private double agreementAmount;
	private double estimatedAmount;
	private boolean isAutoSaved;
	private boolean isRecalledForTender;
	private ArrayList<FinancialBidContractorEntity> contractorSelectionProcessEntities;
	private boolean isOtpVerified;
	private boolean areDEFileUpoladed;
	private boolean isFromMoreScreen;

	public boolean isFromFarwordApproved() {
		return isFromFarwordApproved;
	}

	public void setFromFarwordApproved(boolean fromFarwordApproved) {
		isFromFarwordApproved = fromFarwordApproved;
	}

	private boolean isFromFarwordApproved;
	private String sender;


	/**
	 * Gets sender.
	 *
	 * @return the sender
	 */
	public String getSender() {
		return sender;
	}

	/**
	 * Sets sender.
	 *
	 * @param sender the sender
	 */
	public void setSender(String sender) {
		this.sender = sender;
	}

	/**
	 * Gets receiver.
	 *
	 * @return the receiver
	 */
	public String getReceiver() {
		return receiver;
	}

	/**
	 * Sets receiver.
	 *
	 * @param receiver the receiver
	 */
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	private String receiver;

	/**
	 * Gets status.
	 *
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * Sets status.
	 *
	 * @param status the status
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * Gets client code.
	 *
	 * @return the client code
	 */
	public Integer getClientCode() {
		return clientCode;
	}

	/**
	 * Sets client code.
	 *
	 * @param clientCode the client code
	 */
	public void setClientCode(Integer clientCode) {
		this.clientCode = clientCode;
	}

	private Integer clientCode;
	private String status;
	/**
	 * The Current location.
	 */
	Location currentLocation;

	/**
	 * Gets search value.
	 *
	 * @return the search value
	 */
	public String getSearchValue() {
		return searchValue;
	}

	/**
	 * Sets search value.
	 *
	 * @param searchValue the search value
	 */
	public void setSearchValue(String searchValue) {
		this.searchValue = searchValue;
	}

	private String searchValue;

	/**
	 * Gets ulb code.
	 *
	 * @return the ulb code
	 */
	public String getUlbCode() {
		return ulbCode;
	}

	/**
	 * Sets ulb code.
	 *
	 * @param ulbCode the ulb code
	 */
	public void setUlbCode(String ulbCode) {
		this.ulbCode = ulbCode;
	}

	private String ulbCode;

	@SuppressLint("StringFormatMatches")
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		secureScreen(MainActivity.this);
		super.onCreate(savedInstanceState);
		context = this;
		loginDetails = Utils.getLoginDetails(context);
		updatedFCMToken(context);
		getLastLocation();
		getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);
		if (Utils.isAdmin(context)) {
			setContentView(R.layout.activity_main_commissioner_admin);
		} else if (Utils.isSuperAdmin(context)) {
			setContentView(R.layout.activity_main_superadmin);

		} else {
			setContentView(R.layout.activity_main);

		}
		toolbar = findViewById(R.id.toolbar);
		contentView = findViewById(R.id.contentView);
		drawer = findViewById(R.id.drawer_layout);
		ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
				this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
		drawer.addDrawerListener(toggle);
		toggle.syncState();


		navigationView = findViewById(R.id.nav_view);
		navigationView.setItemIconTintList(null);
		navigationView.setNavigationItemSelectedListener(this);
		Menu menu = navigationView.getMenu();
		for (int i = 0; i < menu.size(); i++) {
			MenuItem mi = menu.getItem(i);
			SubMenu subMenu = mi.getSubMenu();
			if (subMenu != null && subMenu.size() > 0) {
				for (int j = 0; j < subMenu.size(); j++) {
					MenuItem subMenuItem = subMenu.getItem(j);
					applyFontToMenuItem(subMenuItem);
				}
			}
			//the method we have create in activity
			applyFontToMenuItem(mi);
		}
		// find MenuItem you want to change
		MenuItem item = menu.findItem(R.id.nav_footer_item);
		item.setTitle(" V." + AppVersionName.getAppVersionName(this) + " | " + getString(R.string.copyright, Utils.getCurrentYear()));
		drawer.setScrimColor(Color.TRANSPARENT);
		drawer.addDrawerListener(new DrawerLayout.SimpleDrawerListener() {
									 @Override
									 public void onDrawerSlide(View drawer, float slideOffset) {

										 String imagePath = Utils.getLoginDetails(context).getPhotoPath();

										 Picasso.get().load(HttpHelper.IMAGE_URL + imagePath)
												 .placeholder(R.drawable.ic_profile_place_holder)
												 .into(employee_image);

										 contentView.setX(navigationView.getWidth() * slideOffset);
										 DrawerLayout.LayoutParams lp =
												 (DrawerLayout.LayoutParams) contentView.getLayoutParams();
										 lp.height = drawer.getHeight() -
												 (int) (drawer.getHeight() * slideOffset * 0.3f);
										 lp.topMargin = (drawer.getHeight() - lp.height) / 2;
										 contentView.setLayoutParams(lp);
									 }

									 @Override
									 public void onDrawerClosed(View drawerView) {
									 }
								 }
		);
		try {
			if (NetworkConnectivityUtils.checkForNetworkConnectivity(MainActivity.this)) {
				Utils.requestForCounts(MainActivity.this, getContentResolver());
			}
			HideKeyBordUtils.hideSoftKeyBoard(MainActivity.this);

			changeUnreadCountSideMenu();
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
		DrawerLayout drawer = findViewById(R.id.drawer_layout);
		drawer.addDrawerListener(new DrawerLayout.DrawerListener() {

			@Override
			public void onDrawerSlide(View drawerView, float slideOffset) {
				//Called when a drawer's position changes.
			}

			@Override
			public void onDrawerOpened(View drawerView) {

				if (NetworkConnectivityUtils.checkForNetworkConnectivity(MainActivity.this)) {
					Utils.requestForCounts(MainActivity.this, getContentResolver());
				}

				HideKeyBordUtils.hideSoftKeyBoard(MainActivity.this);
				try {
					changeUnreadCountSideMenu();
				} catch (Exception e) {
					Log.e(Utils.EXCEPTION, e.toString());
				}
			}

			@Override
			public void onDrawerClosed(View drawerView) {
				// Called when a drawer has settled in a completely closed state.
			}

			@Override
			public void onDrawerStateChanged(int newState) {
				// Called when the drawer motion state changes. The new state will be one of STATE_IDLE, STATE_DRAGGING or STATE_SETTLING.
			}
		});


		// set up LocationClient
		mLocationClient = new GoogleApiClient.Builder(this)
				.addApi(LocationServices.API)
				.addConnectionCallbacks(this)
				.addOnConnectionFailedListener(this)
				.build();
		runClearCacheThread();
		showDashboard();
		SharedPreferences preferences = GCMPreferencesUtils.getGCMPreferences(context);
		boolean status = preferences.getBoolean("dont_show_update_status", false);
		if (!status) {
		//	updateApp();
		}

		getFragmentManager().addOnBackStackChangedListener(() -> {

		});

	}


	private void applyFontToMenuItem(MenuItem mi) {
		font = Typeface.createFromAsset(getAssets(), "fonts/Quicksand-Regular.ttf");
		SpannableString mNewTitle = new SpannableString(mi.getTitle());
		mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
		mi.setTitle(mNewTitle);
	}

//	private void updateApp() {
//		try {
//			currentVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
//			if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
//				//  getVersionCode();
//				new VersionChecker(MainActivity.this).execute(context.getPackageName());
//
//			}
//		} catch (PackageManager.NameNotFoundException e) {
//			Log.e(Utils.EXCEPTION, e.toString());
//		}
//	}

	private void getVersionCode() {
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
		APIService apiService = ApiUtils.getAPIService();
		//  progressBar.setVisibility(View.VISIBLE);
		apiService.getVersionCode(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {
				Log.w("Http", "" + response.toString());
				if (response.code() == Utils.OK) {
					JsonObject object = Objects.requireNonNull(response.body()).getAsJsonObject();
					onlineVersion = String.valueOf(object.get("mobileVersion").getAsString());
					if (!currentVersion.equals(onlineVersion)) {
						FragmentManager manager = getSupportFragmentManager();
						DialogFragment logoutFragment = UpdateFragmentDialog.newInstance(getString(R.string.check_update));
						FragmentTransaction fragmentTransaction = manager.beginTransaction();
						logoutFragment.show(fragmentTransaction, "Dialog");
					}
				} else if (response.code() == Utils.UNAUTHORISED) {
					String msg = "Session expired";
					try {
						assert response.errorBody() != null;
						msg = response.errorBody().string();
					} catch (Exception e) {
						Log.e(Utils.EXCEPTION, e.toString());
					}
					Utils.sessionExpired(context, "" + msg);
				}
			}

			@Override
			public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {

			}
		});
	}

	/**
	 * Sets toolbar title.
	 *
	 * @param title the title
	 */
	public void setToolbarTitle(String title) {
		toolbar.setTitle(title);
	}

	private void showDashboard() {
		try {
			Fragment fragment;
			if (loginDetails == null) {
				Intent i = new Intent(MainActivity.this, LoginActivity.class);
				startActivity(i);
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
					finishAffinity();
				}
			} else {
				if (NetworkConnectivityUtils.checkForNetworkConnectivity(MainActivity.this)) {
					Utils.requestForCounts(context, context.getContentResolver());
				}

				if (NetworkConnectivityUtils.checkForNetworkConnectivity(MainActivity.this)) {
					getSchemesData();
				}
				if (Utils.getPermission2(context, Utils.PERMISSION_MOB_ANALYTICS)) {
					fragment = new SuperAdminDashboardFragment();
				} else {
					fragment = new FragmentWorksTabParent();
				}
				FragmentManager manager = getSupportFragmentManager();
				FragmentTransaction ft = manager.beginTransaction();
				ft.replace(R.id.container, fragment);
				ft.commit();
				Calendar cal = Calendar.getInstance();
				currentDay = cal.get(Calendar.DAY_OF_MONTH);
				int day = GCMPreferencesUtils.getGCMPreferences(getApplicationContext()).
						getInt(getString(R.string.day_of_today), 0);
				if (!loginDetails.isSuperAdmin()) {
					if (day != currentDay) {
						if (NetworkConnectivityUtils.checkForNetworkConnectivity(getApplication())) {
							showdailog();
						}
					}
				}
			}
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
	}

	private void getSchemesData() {
		APIService apiService = ApiUtils.getAPIService();
//        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
		apiService.getSchemesList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {
				try {
					if (response.isSuccessful()) {
						JsonObject jsonObject1 = Objects.requireNonNull(response.body()).getAsJsonObject();
						JsonArray jsonArray = jsonObject1.getAsJsonArray("scheme");
						ArrayList<SchemesListEntity> schemesList = new Gson().fromJson(jsonArray, new TypeToken<List<SchemesListEntity>>() {
						}.getType());
						if (schemesList != null) {
							saveSchemeListData(schemesList);
						}

					} else if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = Objects.requireNonNull(response.errorBody()).string();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(MainActivity.this, "" + msg);
					} else {
						Toast.makeText(context,
								context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
								.show();
					}
				} catch (Exception e) {
					Log.e(Utils.EXCEPTION, e.toString());
				}

			}
			@Override
			public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
				t.printStackTrace();
				Toast.makeText(context,
						context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
						.show();
			}
		});
	}

	private void saveSchemeListData(List<SchemesListEntity> entity) {
		List<SchemesListEntity> schemesListEntityList = SchemesDAO.loadAllSchemes(context);

		try {
			if (schemesListEntityList.size() == 0 && entity != null && !entity.isEmpty()) {
				SchemesDAO.saveOrUpdateScheme(context, entity, 0);
			}
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
	}

	private void showdailog() {
		// Ensure the Activity is not finishing or destroyed
		if (isFinishing() || isDestroyed()) {
			return;
		}

		final AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
		LayoutInflater layoutInflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
		View view = layoutInflater.inflate(R.layout.summery_fragment_popup, null);

		// Initialize views
		msg_tv = view.findViewById(R.id.msg_tv);
		TextView date_tv = view.findViewById(R.id.date_tv);
		gridView = view.findViewById(R.id.gridView);
		TextView cancel_iv = view.findViewById(R.id.canacel_iv);
		TextView dont_show_tv = view.findViewById(R.id.dont_show_tv);

		// Set visibility
		cancel_iv.setVisibility(View.VISIBLE);
		dont_show_tv.setVisibility(View.VISIBLE);

		// Set the date
		Calendar c = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());
		String formattedDate = df.format(c.getTime());
		date_tv.setText(formattedDate);

		// Set the custom view for the dialog
		builder.setView(view);

		// Create and show the dialog
		alertDialog = builder.create();
		alertDialog.setCanceledOnTouchOutside(true);

		// Ensure dialog is shown only if the Activity is valid
		if (!isFinishing() && !isDestroyed()) {
			alertDialog.show();
		}

		// Fetch data
		getSummeryListData();

		// Set click listeners
		dont_show_tv.setOnClickListener(view1 -> {
			SharedPreferences preferences = GCMPreferencesUtils.getGCMPreferences(context);
			SharedPreferences.Editor editor = preferences.edit();
			editor.putInt(getString(R.string.day_of_today), currentDay);
			editor.apply();
			if (alertDialog != null && alertDialog.isShowing()) {
				alertDialog.dismiss();
			}
		});

		cancel_iv.setOnClickListener(v -> {
			if (alertDialog != null && alertDialog.isShowing()) {
				alertDialog.dismiss();
			}
		});
	}

	@Override
	protected void onDestroy() {
		super.onDestroy();
		// Dismiss the dialog to prevent leaks
		if (alertDialog != null && alertDialog.isShowing()) {
			alertDialog.dismiss();
		}
	}

	private void getSummeryListData() {
		netHelper = new HttpHelper(context);
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getApplication())) {
			getSummeryList();
		} else {
			Toast.makeText(getApplication(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}
	}

	private void getSummeryList() {
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
		APIService apiService = ApiUtils.getAPIService();
		apiService.getSummeryCount(mobileRequestEntity).enqueue(new Callback<List<SummeryListEntity>>() {
			@Override
			public void onResponse(@NonNull Call<List<SummeryListEntity>> call, @NonNull Response<List<SummeryListEntity>> response) {
				Log.w("Http", "" + response.toString());
				if (response.code() == Utils.OK) {
					summeryListEntities = response.body();
					if (summeryListEntities != null && summeryListEntities.size() > 0) {
						SummeryListGridAdapter adapter = new SummeryListGridAdapter(getApplicationContext(), summeryListEntities);
						gridView.setAdapter(adapter);
					} else {
						msg_tv.setVisibility(View.VISIBLE);
					}
				} else if (response.code() == Utils.UNAUTHORISED) {
					alertDialog.dismiss();
					String msg = "Session expired";
					try {
						assert response.errorBody() != null;
						msg = response.errorBody().string();
					} catch (Exception e) {
						Log.e(Utils.EXCEPTION, e.toString());
					}
					Utils.sessionExpired(MainActivity.this, "" + msg);
				}
			}

			@Override
			public void onFailure(@NonNull Call<List<SummeryListEntity>> call, @NonNull Throwable t) {
				Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

			}
		});

	}

	@Override
	public boolean onNavigationItemSelected(@NonNull MenuItem item) {
		fragment = null;
		Bundle bundle = new Bundle();
		int id = item.getItemId();
		if (id == R.id.nav_check_measure) {
			fragment = new InboxFragmentOffline();
			bundle.putString("comingFrom", "main");
		} else if (id == R.id.nav_work_stage) {
			fragment = new AllWorkStagesFragment();
		} else if (id == R.id.ipwa) {
			fragment = new InPrincipleWorkApprovalSanctionListFragment();
		} else if (id == R.id.nav_works_list) {
			fragment = new FragmentWorksTabParent();
		} else if (id == R.id.nav_analytics) {
			fragment = new SuperAdminDashboardFragment();
		} else if (id == R.id.nav_pending_records) {
			fragment = new PendingRecordListFragment();
		} else if (id == R.id.nav_requisition) {
			fragment = new RequisitionListFragmentNew();
		} else if (id == R.id.nav_inception) {
			fragment = new InceptionListTabParent();
		} else if (id == R.id.nav_estimations) {
			fragment = new LineEstimationsListFragment();
			bundle.putBoolean("is_internal_page", false);
		} else if (id == R.id.nav_admin_sanction) {
			fragment = new AdminSanctionFragmentTabNew();
		} else if (id == R.id.nav_technical_sanction) {
			fragment = new TechnicalSanctionListFragment();
		} else if (id == R.id.nav_technical_eve) {
			fragment = new TESListFragment();
		} else if (id == R.id.nav_financial_bid) {
			fragment = new FinancialBiddingListFragment();

		} else if (id == R.id.nav_nomination) {
			fragment = new NominationListFragment();
		} else if (id == R.id.nav_procurements) {
			fragment = new ProcurementsListFragment();
			bundle.putBoolean("is_internal_page", false);
		} else if (id == R.id.nav_ready_for_loa) {
			fragment = new LOAGenerateListFragment();
		} else if (id == R.id.nav_loa) {
			fragment = new LOAVerifyIssuedListFragment();
		} else if (id == R.id.nav_work_order) {
			fragment = new WorkOrderListFragment();
		} else if (id == R.id.nav_visualisation) {
			fragment = new VisualizationFragment();
		} else if (id == R.id.nav_drafts) {
			fragment = new FragmentDraftsTabParent();
		} else if (id == R.id.nav_outbox) {
			fragment = new FragmentOutbox();
		} else if (id == R.id.nav_sentitems) {
			fragment = new FragmentSentItems();
		} else if (id == R.id.iwa) {
			fragment = new AdminSanctionFargmentTabParent();

		} else if (id == R.id.nav_sync) {
			if (NetworkConnectivityUtils.checkForNetworkConnectivity(MainActivity.this)) {
				// new SyncMasterDataTask().execute();
				new DBUtils(MainActivity.this).syncMasterData(0);
			} else {
				Toast.makeText(MainActivity.this,
						getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
						.show();
			}
		} else if (id == R.id.nav_check_update) {
			updateApp();
		} else if (id == R.id.nav_more) {
			fragment = new MoreFragment();
		} else if (id == R.id.nav_logout) {
			FragmentManager manager = getSupportFragmentManager();
			DialogFragment logoutFragment = FragmentLogoutDialog.newInstance(getString(R.string.logout));
			FragmentTransaction fragmentTransaction = manager.beginTransaction();
			logoutFragment.show(fragmentTransaction, "Dialog");
		}
		if (fragment != null) {
			fragment.setArguments(bundle);
			Fragment topFragment = getTopFragmentIfItBelongsToForm();
			if (topFragment != null) {
				if (topFragment instanceof BOQListFragment) {
					if (((BOQListFragment) topFragment).isFromForm()) {
						showAlert(false);
					} else {
						replaceFragment();
					}
				} else if (topFragment instanceof InternalWorkApprovalListFragment) {

					replaceFragment();

				} else if (topFragment instanceof AdminSanctionTobeCheckedListFragment) {

					replaceFragment();

				} else if (topFragment instanceof TechnicalSanctionListFragment) {

					replaceFragment();

				} else if (!(topFragment instanceof ULBAnalyticsFragment)) {
					showAlert(false);
				} else {
					replaceFragment();
				}
			} else {
				if (topFragment instanceof FilterFragment) {
					getSupportFragmentManager().popBackStack();
				} else if (topFragment instanceof ObservationFilterFragment) {
					getSupportFragmentManager().popBackStack();
				}
				replaceFragment();
			}
		}
		DrawerLayout drawer = findViewById(R.id.drawer_layout);
		drawer.closeDrawer(GravityCompat.START);


		return true;
	}

	/**
	 * Show gps alert.
	 */
	public void showGPSAlert() {
		AlertDialog.Builder builder = new AlertDialog.Builder(this);
		builder.setTitle(R.string.location_not_enabled); // GPS not found
		builder.setMessage(R.string.location_access_enable); // Want to enable?
		builder.setPositiveButton(R.string.ok,
				new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface dialogInterface, int i) {
						Intent viewIntent = new Intent(
								Settings.ACTION_LOCATION_SOURCE_SETTINGS);
						startActivityForResult(viewIntent, LOCATION_ENABLED);
					}
				});
		builder.create().show();
	}

	private void replaceFragment() {
		if (fragment != null) {
			toolbar.getMenu().clear();
			String backStateName = "GPMS Dashboard";
			FragmentManager manager = getSupportFragmentManager();
			manager.popBackStack(backStateName,
					FragmentManager.POP_BACK_STACK_INCLUSIVE);
			FragmentTransaction fragmentTransaction = manager.beginTransaction();
			fragmentTransaction.replace(R.id.container, fragment, backStateName);
			fragmentTransaction.addToBackStack(backStateName);
			fragmentTransaction.commit();
		}
	}

	@Override
	protected void onStart() {
		super.onStart();
		mLocationClient.connect();
		NavigationView navigationView = findViewById(R.id.nav_view);
		navigationView.setNavigationItemSelectedListener(this);

		View headerView = navigationView.getHeaderView(0);
		mNetworkImageView = headerView.findViewById(R.id.header_iv);
		TextView ulbMagnitude = headerView.findViewById(R.id.magnitude_tv);
		employee_image = headerView.findViewById(R.id.employee_image);
		String imagePath = loginDetails.getPhotoPath();
		if (imagePath != null && imagePath.trim().length() != 0) {
			Picasso.get().load(HttpHelper.IMAGE_URL + imagePath)
					.placeholder(R.drawable.ic_profile_place_holder)
					.into(employee_image);
		}
		mImageLoader = CustomVolleyRequestQueue.getInstance(this.getApplicationContext())
				.getImageLoader();
		//Image URL - This can point to any image file supported by Android
		final String url = HttpHelper.IMAGE_URL + "logo-small.png";
		mImageLoader.get(url, ImageLoader.getImageListener(mNetworkImageView,
				R.drawable.white_login_logo, android.R.drawable
						.ic_dialog_alert));
		mNetworkImageView.setImageUrl(url, mImageLoader);

		mNetworkImageView.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (drawer.isDrawerOpen(GravityCompat.START)) {
					drawer.closeDrawer(GravityCompat.START);

				}
				loginDetails = Utils.getLoginDetails(context);
				if (Utils.getPermission2(context, Utils.PERMISSION_MOB_ANALYTICS)) {
					fragment = new SuperAdminDashboardFragment();
				} else {
					fragment = new FragmentWorksTabParent();
				}
				Fragment topFragment = getTopFragmentIfItBelongsToForm();
				if (topFragment != null) {
					showAlert(false);
				} else {
					toolbar.getMenu().clear();
					String backStateName = "GPMS Dashboard";
					FragmentManager manager = getSupportFragmentManager();
					manager.popBackStack(backStateName,
							FragmentManager.POP_BACK_STACK_INCLUSIVE);
					FragmentTransaction fragmentTransaction = manager.beginTransaction();
					fragmentTransaction.replace(R.id.container, fragment, backStateName);
					fragmentTransaction.addToBackStack(backStateName);
					fragmentTransaction.commit();
				}

			}
		});

		ulbMagnitude.setOnClickListener(v -> {
			fragment = new MyProfileFragment();
			Fragment topFragment = getTopFragmentIfItBelongsToForm();
			if (topFragment != null) {
				showAlert(false);
			} else {
				toolbar.getMenu().clear();
				String backStateName = "GPMS Dashboard";
				FragmentManager manager = getSupportFragmentManager();
				manager.popBackStack(backStateName,
						FragmentManager.POP_BACK_STACK_INCLUSIVE);
				FragmentTransaction fragmentTransaction = manager.beginTransaction();
				fragmentTransaction.replace(R.id.container, fragment, backStateName);
				fragmentTransaction.addToBackStack(backStateName);
				fragmentTransaction.commit();
			}
			drawer.closeDrawer(GravityCompat.START);
		});
		try {
			ulbMagnitude.setText(MessageFormat.format("{0}\n{1}", loginDetails.getEmployeeName(), loginDetails.getDesignation()));
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
	}

	@Override
	protected void onStop() {
		// Disconnecting the client invalidates it.
		mLocationClient.disconnect();
		super.onStop();
		Utils.clearClipBoard(MainActivity.this);
	}

	private boolean servicesConnected() {
		// Check that Google Play services is available
		int resultCode = GooglePlayServicesUtil
				.isGooglePlayServicesAvailable(this);
		// If Google Play services is available
		if (resultCode == ConnectionResult.SUCCESS) {
			return true;
		} else {

			// Google Play services unavailable
			Dialog errorDialog = GooglePlayServicesUtil.getErrorDialog(
					resultCode, this, CONNECTION_FAILURE_RESOLUTION_REQUEST);

			// If Google Play services can provide an error dialog
			if (errorDialog != null) {
				// Create a new DialogFragment for the error dialog
				ErrorDialogFragment errorFragment = new ErrorDialogFragment();
				// Set the dialog in the DialogFragment
				errorFragment.setDialog(errorDialog);
				// Show the error dialog in the DialogFragment
				errorFragment.show(getSupportFragmentManager(),
						"Location Services");
			}

			return false;
		}
	}

	@Override
	public void onConnectionFailed(ConnectionResult result) {
		/*
		 * Google Play services can resolve some errors it detects. If the error
		 * has a resolution, try sending an Intent to start a Google Play
		 * services activity that can resolve error.
		 */
		if (result.hasResolution()) {
			try {
				// Start an Activity that tries to resolve the error
				result.startResolutionForResult(this,
						CONNECTION_FAILURE_RESOLUTION_REQUEST);
				/*
				 * Thrown if Google Play services canceled the original
				 * PendingIntent
				 */
			} catch (IntentSender.SendIntentException e) {
				// Log the error
				Log.e(Utils.EXCEPTION, e.toString());
			}
		} else {
			/*
			 * If no resolution is available, display a dialog to the user with
			 * the error.
			 */
			showErrorDialog(result.getErrorCode());
		}
	}

	private void showErrorDialog(int errorCode) {

		// Get the error dialog from Google Play services
		Dialog errorDialog = GooglePlayServicesUtil.getErrorDialog(errorCode,
				this, CONNECTION_FAILURE_RESOLUTION_REQUEST);

		// If Google Play services can provide an error dialog
		if (errorDialog != null) {

			// Create a new DialogFragment in which to show the error dialog
			ErrorDialogFragment errorFragment = new ErrorDialogFragment();

			// Set the dialog in the DialogFragment
			errorFragment.setDialog(errorDialog);

			// Show the error dialog in the DialogFragment
			errorFragment
					.show(getSupportFragmentManager(), "Location Services");
		}
	}

	@Override
	public void onConnectionSuspended(int i) {
	}

	@Override
	public void onConnected(Bundle bundle) {
	}

	/**
	 * Sets all measurement.
	 *
	 * @param boqMeasurementEntity the boq measurement entity
	 * @param index                the index
	 */
	public void setAllMeasurement(BOQMeasurementEntity boqMeasurementEntity, int index) {
		if (boqMeasurementsList == null) {
			boqMeasurementsList = new ArrayList<>();
		}

		if (boqMeasurementsList.size() > index) {
			boqMeasurementsList.remove(index);
		}
		boqMeasurementsList.add(index, boqMeasurementEntity);
	}

	/**
	 * Gets all measurement.
	 *
	 * @return the all measurement
	 */
	public List<BOQMeasurementEntity> getAllMeasurement() {
		return boqMeasurementsList;
	}

	/**
	 * Gets book recording entity.
	 *
	 * @return the book recording entity
	 */
	public MBookRecordingEntity getmBookRecordingEntity() {
		return mBookRecordingEntity;
	}

	/**
	 * Sets book recording entity.
	 *
	 * @param mBookRecordingEntity the m book recording entity
	 */
	public void setmBookRecordingEntity(MBookRecordingEntity mBookRecordingEntity) {
		this.mBookRecordingEntity = mBookRecordingEntity;
		if (mBookRecordingEntity != null) {
			boqMeasurementsList = mBookRecordingEntity.getBoqMeasurementsList();
		} else {
			boqMeasurementsList = null;
		}
	}

	/**
	 * Gets boq measurement at index.
	 *
	 * @param index the index
	 * @return the boq measurement at index
	 */
	public BOQMeasurementEntity getBOQMeasurementAtIndex(int index) {
		if (boqMeasurementsList != null && index < boqMeasurementsList.size()) {
			return boqMeasurementsList.get(index);
		}
		return null;
	}

	/**
	 * Delete boq measurement at index.
	 *
	 * @param index the index
	 */
	public void deleteBOQMeasurementAtIndex(int index) {
		if (boqMeasurementsList != null && index < boqMeasurementsList.size()) {
			boqMeasurementsList.remove(index);
		}
	}

	@Override
	protected void onResume() {
		super.onResume();
		try {
			if (Utils.getFCMData(MainActivity.this) != null && Utils.getFCMData(MainActivity.this).has("isFromFCM")) {
				JsonObject jsonObject = Utils.getFCMData(context);
				if (jsonObject != null && !jsonObject.get("moduleName").isJsonNull() && !jsonObject.get("action").isJsonNull()) {
					FCMUtils.fCMNotificationNavigation(MainActivity.this, jsonObject.get("moduleName").getAsString(), jsonObject.get("action").getAsString(), !jsonObject.get("winCode").isJsonNull() ? jsonObject.get("winCode").getAsString() : null, !jsonObject.get("referenceNumber").isJsonNull() ? jsonObject.get("referenceNumber").getAsString() : null, !jsonObject.get("nextApproverEmployeeDesignationId").isJsonNull() ? jsonObject.get("nextApproverEmployeeDesignationId").getAsString() : null);
				}
			}
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
		LocalBroadcastManager.getInstance(this).registerReceiver(
				updateProfileReceiver, new IntentFilter("USERPROFILE_UPDATED"));

		LocalBroadcastManager.getInstance(this).registerReceiver(
				logoutReceiver, new IntentFilter("LOGOUT"));

		if (!Utils.isAutoTimeEnabled(this)) {
			FragmentSetAutoTimeDialog dialog = FragmentSetAutoTimeDialog
					.newInstance(getString(R.string.auto_time_header));
			dialog.show(getSupportFragmentManager(), "dialog");
		} else if (!LocationAlertUtils.isLocationEnabled(this)) {
			showGPSAlert();
		}
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(MainActivity.this)) {
			updateApp();
		}
	}

	@Override
	protected void onPause() {
		super.onPause();
		LocalBroadcastManager.getInstance(this).unregisterReceiver(
				updateProfileReceiver);

		LocalBroadcastManager.getInstance(this).unregisterReceiver(
				logoutReceiver);
	}

	@Override
	public void onBackPressed() {
		if (drawer.isDrawerOpen(GravityCompat.START)) {
			drawer.closeDrawers();
			return;
		}

		if (isFilterView) {
			if (!isFilterApplied) {
				FragmentManager manager = getSupportFragmentManager();
				Fragment fragment = manager.findFragmentById(R.id.container);
				if (fragment instanceof FilterFragment) {
					((FilterFragment) fragment).clearFilter();
				} else if (fragment instanceof ObservationFilterFragment) {
					((ObservationFilterFragment) fragment).clearFilterData(0);
				}
			}
			getSupportFragmentManager().popBackStack();
			isFilterView = false;
			return;
		}
		Fragment topFragment = getTopFragmentIfItBelongsToForm();
		if (topFragment != null) {
			if (topFragment instanceof MBookFormFragmentKGNew) {
				((MBookFormFragmentKGNew) topFragment).previous_tv.performClick();
			} else if (topFragment instanceof MBookFormFragmentLastPageNew) {
				((MBookFormFragmentLastPageNew) topFragment).onBack();
			} else if (topFragment instanceof MBookApprovalFragmentKGNew) {
				((MBookApprovalFragmentKGNew) topFragment).previous_tv.performClick();
			} else if (topFragment instanceof MBookApprovalFragmentLastPage) {
				((MBookApprovalFragmentLastPage) topFragment).onBack();
			} else if (topFragment instanceof ULBAnalyticsFragment) {
				((ULBAnalyticsFragment) topFragment).hideCircularReveal();
			} else if (topFragment instanceof MBookTestCheckViewFragmentNew) {
				((MBookTestCheckViewFragmentNew) topFragment).previous_tv.performClick();
			} else if (topFragment instanceof DocumentsListFragment) {
				((DocumentsListFragment) topFragment).onBack();
			} else if (topFragment instanceof FortNightReportFragment) {
				((FortNightReportFragment) topFragment).onBack();
			} else if (topFragment instanceof DocumentsForCommissioner) {
				((DocumentsForCommissioner) topFragment).onBack();
			}
		} else {
			Fragment f = getTopFragment();
			if (f instanceof SuperAdminDashboardFragment) {
				if (((SuperAdminDashboardFragment) f).isLastTab()) {
					onBack();
				}
			} else {
				onBack();

			}
		}
	}

	/**
	 * Gets top fragment.
	 *
	 * @return the top fragment
	 */
	public Fragment getTopFragment() {
		Fragment topFragment = null;

		FragmentManager manager = getSupportFragmentManager();
		if (manager.getFragments() != null && manager.getFragments().size() > 0) {
			for (int i = manager.getFragments().size() - 1; i >= 0; i--) {
				topFragment = manager.getFragments().get(i);
				if (topFragment != null) {
					break;
				}
			}
		}
		return topFragment;
	}

	/**
	 * Gets top fragment if it belongs to form.
	 *
	 * @return the top fragment if it belongs to form
	 */
	@SuppressLint("RestrictedApi")
	public Fragment getTopFragmentIfItBelongsToForm() {
		FragmentManager manager = getSupportFragmentManager();
		manager.getFragments();
		if (manager.getFragments().size() > 0) {
			Fragment topFragment = null;
			for (int i = manager.getFragments().size() - 1; i >= 0; i--) {
				topFragment = manager.getFragments().get(i);
				if (topFragment != null) {
					break;
				}
			}
			if (topFragment != null) {
				String topFragmentClassName = topFragment.getClass().getName();

				if (topFragmentClassName.equals(MBookFormFragmentKGNew.class.getName())
						|| topFragmentClassName.equals(MBookFormFragmentLastPageNew.class.getName())
						|| topFragmentClassName.equals(MBookApprovalFragmentKGNew.class.getName())
						|| topFragmentClassName.equals(MBookApprovalFragmentLastPage.class.getName())
						|| topFragmentClassName.equals(BOQListFragment.class.getName())
						|| topFragmentClassName.equals(ULBAnalyticsFragment.class.getName())
						|| topFragmentClassName.equals(DocumentsListFragment.class.getName())
						|| topFragmentClassName.equals(DocumentsForCommissioner.class.getName())
						|| topFragmentClassName.equals(FortNightReportFragment.class.getName())
						|| topFragmentClassName.equals(AdminSanctionFargmentTabParent.class.getName())
						|| topFragmentClassName.equals(AdminSanctionTobeCheckedListFragment.class.getName())
						|| topFragmentClassName.equals(TechnicalSanctionListFragment.class.getName())
				) {
					return topFragment;
				}


				return null;
			}
			return null;
		}
		return null;
	}

	/**
	 * Show alert.
	 *
	 * @param isBackButtonClick the is back button click
	 */
	public void showAlert(final boolean isBackButtonClick) {
		AlertDialog.Builder dialog = new AlertDialog.Builder(MainActivity.this);
		dialog.setMessage(getString(R.string.form_warning_alert));
		dialog.setPositiveButton(getString(R.string.ok), (dialog12, which) -> {
			if (isBackButtonClick) {
				onBack();
			} else {
				toolbar.getMenu().clear();
				clearLayoutsWhichAreNotInBackstack();
				clearFragmentsWhichAreNotInBackstack();
				clearBackStack();
				String backStateName = "GPMS Dashboard";
				FragmentManager manager = getSupportFragmentManager();
				manager.popBackStack(backStateName,
						FragmentManager.POP_BACK_STACK_INCLUSIVE);
				FragmentTransaction fragmentTransaction = manager.beginTransaction();
				fragmentTransaction.replace(R.id.container, fragment, backStateName);
				fragmentTransaction.addToBackStack(backStateName);
				fragmentTransaction.commit();
			}

			boqMeasurementsList = null;
			mBookRecordingEntity = null;
			mbookTestCheckList = null;
		});

		dialog.setNegativeButton(getString(R.string.cancel), (dialog1, which) -> {
		});

		dialog.show();
	}

	/**
	 * On back.
	 */
	public void onBack() {
		// form fragment fix
		// Here we should clear the toolbar because we are moving from one fragment to another fragment.
		toolbar.getMenu().clear();
		clearLayoutsWhichAreNotInBackstack();
		clearFragmentsWhichAreNotInBackstack();

		try {
			super.onBackPressed();


			Fragment f = getSupportFragmentManager().findFragmentById(R.id.container);
			if (f == null) {
				super.onBackPressed();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void clearLayoutsWhichAreNotInBackstack() {
		//for overlapping issue
		Integer[] nonBackStackEntries = new Integer[]{R.id.mbook_last_page,
				R.id.mbook_approval_measurements, R.id.mbook_measurements};
		FrameLayout layout = findViewById(R.id.container);
		for (Integer nonBackStackEntry : nonBackStackEntries) {
			View view = layout.findViewById(nonBackStackEntry);
			if (view != null) {
				layout.removeView(view);
			}
		}

	}

	@SuppressLint("RestrictedApi")
	private void clearFragmentsWhichAreNotInBackstack() {
		FragmentManager manager = getSupportFragmentManager();

		//for page navigation purpose
		for (int i = 0; i < manager.getFragments().size(); i++) {
			Fragment frag = manager.getFragments().get(i);
			if (frag != null) {
				FragmentTransaction fragmentTransaction = manager.beginTransaction();
				fragmentTransaction.remove(frag);
				fragmentTransaction.commit();
			}
		}
	}

	/**
	 * Gets last location.
	 *
	 * @return the last location
	 */
/*public Location getLastLocation() {
		// If Google Play Services is available
		if (servicesConnected()) {


			return LocationServices.FusedLocationApi.getLastLocation(mLocationClient);
		} else {
			return null;
		}
	}*/
	public Location getLastLocation() {

		// If Google Play Services is available
		if (servicesConnected()) {

			FusedLocationProviderClient fusedLocationClient = LocationServices.getFusedLocationProviderClient(context);
			if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
				// TODO: Consider calling
				//    ActivityCompat#requestPermissions
				// here to request the missing permissions, and then overriding
				//   public void onRequestPermissionsResult(int requestCode, String[] permissions,
				//                                          int[] grantResults)
				// to handle the case where the user grants the permission. See the documentation
				// for ActivityCompat#requestPermissions for more details.
				return currentLocation;
			}
			fusedLocationClient.getLastLocation().addOnSuccessListener(MainActivity.this, location -> {
				currentLocation = location;    // Logic to handle location object
			});
//			if (SDK_INT >= 30) {
//				MyLocation myLocation = new MyLocation();
//				myLocation.getLocation(this, new MyLocation.LocationResult() {
//					@Override
//					public void gotLocation(Location location) {
//						currentLocation = location;    // Logic to handle location object
//						Log.e("gotLocation", "1 -" + location.toString());
//
//					}
//				});
//			}
//			if (SDK_INT >= 30) {
//					// Fetching the one time current location.
//					LocationManager locationManager  = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
//
//					// Handle runtime location permission, before calling this method, otherwise it will through the SecurityException.// Provider, executor and Consumer<Location> cannot be passed null.
//// CancelationRequest object can be passed as null.
//					locationManager.getCurrentLocation(LocationManager.NETWORK_PROVIDER, null,locationCallback2);
//
//				} else {
//					// Keep using the legacy code, such as LocationManager.requestSingleUpdate()
//				}
			return currentLocation;

		} else {


			return null;
		}
	}

	private void runClearCacheThread() {
		Thread clearCacheThread = new Thread(() -> {
			try {
				// Clear cache via ContentResolver
				ClearCacheUtility.clearCache(getContentResolver(), MainActivity.this);
			} catch (IllegalArgumentException e) {
				Log.e("ClearCacheThread", "Invalid URI: " + e.getMessage());
			} catch (IOException e) {
				Log.e("ClearCacheThread", "IOException: " + e.getMessage());
			}

			// Delete image from gallery
			try {
				File dir = new File(Environment.getExternalStorageDirectory() + "/Camera360");
				ClearCacheUtility.deleteDirectory(dir, MainActivity.this);
			} catch (IOException e) {
				Log.e("ClearCacheThread", "Failed to delete directory: " + e.getMessage());
			}
		});
		clearCacheThread.start();
	}

	private void clearBackStack() {
		FragmentManager manager = getSupportFragmentManager();
		if (manager.getBackStackEntryCount() > 0) {
			FragmentManager.BackStackEntry first = manager.getBackStackEntryAt(0);
			manager.popBackStack(first.getId(), FragmentManager.POP_BACK_STACK_INCLUSIVE);
		}
	}

	/**
	 * Change unread count side menu.
	 */
	public void changeUnreadCountSideMenu() {
		UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context, SPHelper.getSP(context, "empDesgId"));
		Menu menu = navigationView.getMenu();


		MenuItem nav_workSearch = menu.findItem(R.id.nav_work_stage);
		//  MenuItem nav_drawing = menu.findItem(R.id.nav_drawing);
		MenuItem nav_inception = menu.findItem(R.id.nav_inception);
		MenuItem nav_estimations_count = menu.findItem(R.id.nav_estimations);
		MenuItem nav_admin_sanction_count = menu.findItem(R.id.nav_admin_sanction);
		MenuItem nav_technical_sanction = menu.findItem(R.id.nav_technical_sanction);
		MenuItem nav_procurements_count = menu.findItem(R.id.nav_procurements);
		MenuItem nav_technical_eve_count = menu.findItem(R.id.nav_technical_eve);
		MenuItem nav_financial_bid_count = menu.findItem(R.id.nav_financial_bid);
		MenuItem nav_nomination_count = menu.findItem(R.id.nav_nomination);
		MenuItem nav_loa = menu.findItem(R.id.nav_loa);

		MenuItem nav_checkMeasure = menu.findItem(R.id.nav_check_measure);
		MenuItem nav_detailed_estimations = menu.findItem(R.id.nav_detailed_estimations);
		MenuItem nav_visualisation = menu.findItem(R.id.nav_visualisation);
		MenuItem nav_drafts = menu.findItem(R.id.nav_drafts);
		MenuItem nav_outbox = menu.findItem(R.id.nav_outbox);
		MenuItem nav_sentRecords = menu.findItem(R.id.nav_sentitems);
		MenuItem nav_analytics = menu.findItem(R.id.nav_analytics);
		MenuItem nav_ipwa = menu.findItem(R.id.ipwa);
		MenuItem nav_requisition = menu.findItem(R.id.nav_requisition);
		MenuItem nav_works_list = menu.findItem(R.id.nav_works_list);
		MenuItem nav_iwa = menu.findItem(R.id.iwa);
		MenuItem nav_sync = menu.findItem(R.id.nav_sync);
		MenuItem nav_ready_for_loa = menu.findItem(R.id.nav_ready_for_loa);
		MenuItem nav_work_order = menu.findItem(R.id.nav_work_order);

		//Showing last  sync date and time
		long lastSyncTime = SPHelper.getSyncTime(context, context.getString(R.string.pref_master_last_sync_time));
		Date lastDFate = DateAndTimeUtils.getFormattedDateFor(DateAndTimeUtils.getTotalDateFormatted(lastSyncTime));
		Date currentDate = DateAndTimeUtils.getFormattedDateFor(DateAndTimeUtils.getTotalDateFormatted(new Date().getTime()));
		String lastSyncDate;
		if (lastDFate.before(currentDate)) {
			lastSyncDate = DateAndTimeUtils.getTotalDateFormatted(lastSyncTime);
			nav_sync.setTitle("Sync (Last Sync- " + lastSyncDate + ")");

		} else {
			lastSyncDate = DateAndTimeUtils.getFormattedTime(lastSyncTime);
			nav_sync.setTitle("Sync (Last Sync- " + lastSyncDate + ")");
		}

		SpannableString nav_syncTitle = new SpannableString(nav_sync.getTitle());
		nav_syncTitle.setSpan(new RelativeSizeSpan(0.8f), 5, nav_syncTitle.length(), 0); // set size
		nav_syncTitle.setSpan(new CustomTypefaceSpan("", font), 0, nav_syncTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
		nav_sync.setTitle(nav_syncTitle);


		if (loginDetails.getPermissions() != null && !loginDetails.getPermissions().isEmpty()) {
			List<PermissionEntityNew> permissionEntities = loginDetails.getPermissions();

			try {


				if (unreadCountEntity.getUnreadRequisitionCount() > 0) {
					nav_requisition.setTitle(getResources().getString(R.string.requisition) +
							" ( " + String.valueOf(unreadCountEntity.getUnreadRequisitionCount()) + " )");
					SpannableString mNewTitle = new SpannableString(nav_requisition.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_requisition.setTitle(mNewTitle);
				} else {
					nav_requisition.setTitle(getResources().getString(R.string.requisition) +
							"   ");
					SpannableString mNewTitle = new SpannableString(nav_requisition.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_requisition.setTitle(mNewTitle);
				}


				nav_workSearch.setTitle(SPHelper.getSP(context, "worksLabel") + " Search" + "  ");
				SpannableString workSearch = new SpannableString(nav_workSearch.getTitle());
				workSearch.setSpan(new CustomTypefaceSpan("", font), 0, workSearch.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
				nav_workSearch.setTitle(workSearch);

				nav_works_list.setTitle(SPHelper.getSP(context, "worksLabel") + "s");
				SpannableString workS = new SpannableString(nav_works_list.getTitle());
				workS.setSpan(new CustomTypefaceSpan("", font), 0, workS.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
				nav_works_list.setTitle(workS);


				if (unreadCountEntity.getInceptionCount() > 0) {
					nav_inception.setTitle(SPHelper.getSP(context, LabelUtils.INCEPTION_LABEL)+
							" ( " + String.valueOf(unreadCountEntity.getInceptionCount()) + " )");
					SpannableString mNewTitle = new SpannableString(nav_inception.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_inception.setTitle(mNewTitle);
				} else {
					nav_inception.setTitle(SPHelper.getSP(context, LabelUtils.INCEPTION_LABEL));
					SpannableString mNewTitle = new SpannableString(nav_inception.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_inception.setTitle(mNewTitle);
				}

				if (unreadCountEntity.getUnreadEstimatesCount() > 0) {
					nav_estimations_count.setTitle(SPHelper.getSP(context, LabelUtils.ESTIMATION_LABEL) +
							" ( " + unreadCountEntity.getUnreadEstimatesCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_estimations_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_estimations_count.setTitle(mNewTitle);
				} else {
					nav_estimations_count.setTitle(SPHelper.getSP(context, LabelUtils.ESTIMATION_LABEL));
					SpannableString mNewTitle = new SpannableString(nav_estimations_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_estimations_count.setTitle(mNewTitle);
				}


				if (unreadCountEntity.getInprinciplesCount() > 0) {
					nav_ipwa.setTitle(SPHelper.getSP(context, LabelUtils.IN_PRINCIPAL_WORK_APPROVAL_ABBREVATION) +
							" ( " + unreadCountEntity.getInprinciplesCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_ipwa.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_ipwa.setTitle(mNewTitle);

				} else {
					nav_ipwa.setTitle("" + SPHelper.getSP(context, LabelUtils.IN_PRINCIPAL_WORK_APPROVAL_ABBREVATION) + "   ");
					SpannableString ipwaTitle = new SpannableString(nav_ipwa.getTitle());
					ipwaTitle.setSpan(new CustomTypefaceSpan("", font), 0, ipwaTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_ipwa.setTitle(ipwaTitle);
				}
				if (unreadCountEntity.getAsnOrGOsCount() > 0) {
					nav_iwa.setTitle("" + SPHelper.getSP(context, LabelUtils.UD_ASN_LABEL) +
							"(" + unreadCountEntity.getAsnOrGOsCount() + ")");
					SpannableString iwaTitle = new SpannableString(nav_iwa.getTitle());
					iwaTitle.setSpan(new CustomTypefaceSpan("", font), 0, iwaTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_iwa.setTitle(iwaTitle);
				} else {
					nav_iwa.setTitle(SPHelper.getSP(context, LabelUtils.UD_ASN_LABEL) +
							"  ");
					SpannableString mNewTitle = new SpannableString(nav_iwa.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_iwa.setTitle(mNewTitle);
				}
				if (unreadCountEntity.getUnreadProcurementsCount() > 0) {
					nav_procurements_count.setTitle(getResources().getString(R.string.procurement) +
							" ( " + unreadCountEntity.getUnreadProcurementsCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_procurements_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_procurements_count.setTitle(mNewTitle);
				} else {
					nav_procurements_count.setTitle(getResources().getString(R.string.procurement) +
							"   ");
					SpannableString mNewTitle = new SpannableString(nav_procurements_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_procurements_count.setTitle(mNewTitle);
				}

				if (unreadCountEntity.getUnreadAsnCount() > 0 || unreadCountEntity.getUnreadAuthorityCount() > 0) {
					int asnTsnCount = unreadCountEntity.getUnreadAsnCount() + unreadCountEntity.getUnreadAuthorityCount();
					nav_admin_sanction_count.setTitle((loginDetails.getAdminSanctionAbbrevation()) +
							" ( " + asnTsnCount + " )");
					SpannableString mNewTitle = new SpannableString(nav_admin_sanction_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_admin_sanction_count.setTitle(mNewTitle);
				} else {
					nav_admin_sanction_count.setTitle(loginDetails.getAdminSanctionAbbrevation() +
							"   ");
					SpannableString mNewTitle = new SpannableString(nav_admin_sanction_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_admin_sanction_count.setTitle(mNewTitle);
				}


				if (unreadCountEntity.getUnreadTsnCount() > 0) {
					nav_technical_sanction.setTitle("" + SPHelper.getSP(context, LabelUtils.TECHNICAL_SANCTION_ABBREVATION) +
							" ( " + unreadCountEntity.getUnreadTsnCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_technical_sanction.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_technical_sanction.setTitle(mNewTitle);
				} else {
					nav_technical_sanction.setTitle("" + SPHelper.getSP(context, LabelUtils.TECHNICAL_SANCTION_ABBREVATION) +
							"   ");
					SpannableString mNewTitle = new SpannableString(nav_technical_sanction.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_technical_sanction.setTitle(mNewTitle);
				}
				//}


				if (unreadCountEntity.getUnreadTESCount() > 0) {
					nav_technical_eve_count.setTitle(getResources().getString(R.string.tes) +
							"   ( " + unreadCountEntity.getUnreadTESCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_technical_eve_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_technical_eve_count.setTitle(mNewTitle);
				} else {
					nav_technical_eve_count.setTitle(getResources().getString(R.string.tes) +
							"  ");
					SpannableString mNewTitle = new SpannableString(nav_technical_eve_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_technical_eve_count.setTitle(mNewTitle);
				}

				if (unreadCountEntity.getUnreadFBCount() > 0) {
					nav_financial_bid_count.setTitle(getResources().getString(R.string.finance_bidding) +
							"   ( " + unreadCountEntity.getUnreadFBCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_financial_bid_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_financial_bid_count.setTitle(mNewTitle);
				} else {
					nav_financial_bid_count.setTitle(getResources().getString(R.string.finance_bidding) +
							"  ");
					SpannableString mNewTitle = new SpannableString(nav_financial_bid_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_financial_bid_count.setTitle(mNewTitle);
				}

				if (unreadCountEntity.getUnreadNominationCount() > 0) {
					nav_nomination_count.setTitle(getResources().getString(R.string.nomination) +
							"   ( " + unreadCountEntity.getUnreadNominationCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_nomination_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_nomination_count.setTitle(mNewTitle);
				} else {
					nav_nomination_count.setTitle(getResources().getString(R.string.nomination) +
							"  ");
					SpannableString mNewTitle = new SpannableString(nav_nomination_count.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_nomination_count.setTitle(mNewTitle);
				}
				if (unreadCountEntity.getToBeGeneratedLOACount() > 0) {
					nav_ready_for_loa.setTitle(getResources().getString(R.string.ready_loa) +
							" ( " + unreadCountEntity.getToBeGeneratedLOACount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_ready_for_loa.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_ready_for_loa.setTitle(mNewTitle);
				} else {
					nav_ready_for_loa.setTitle(getResources().getString(R.string.ready_loa) +
							"  ");
					SpannableString mNewTitle = new SpannableString(nav_ready_for_loa.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_ready_for_loa.setTitle(mNewTitle);
				}

				if (unreadCountEntity.getLoaCount() > 0) {
					nav_loa.setTitle(getResources().getString(R.string.loa) +
							"   ( " + unreadCountEntity.getLoaCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_loa.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_loa.setTitle(mNewTitle);
				} else {
					nav_loa.setTitle(getResources().getString(R.string.loa) +
							"  ");
					SpannableString mNewTitle = new SpannableString(nav_loa.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_loa.setTitle(mNewTitle);
				}
				if (unreadCountEntity.getWoCount() > 0) {
					nav_work_order.setTitle(getResources().getString(R.string.work_order) +
							"   ( " + unreadCountEntity.getWoCount() + " )");
					SpannableString mNewTitle = new SpannableString(nav_work_order.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_work_order.setTitle(mNewTitle);
				} else {
					nav_work_order.setTitle(getResources().getString(R.string.work_order) +
							"  ");
					SpannableString mNewTitle = new SpannableString(nav_work_order.getTitle());
					mNewTitle.setSpan(new CustomTypefaceSpan("", font), 0, mNewTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
					nav_work_order.setTitle(mNewTitle);
				}
			} catch (Exception e) {
				Log.e(Utils.EXCEPTION,e.toString());
			}

			try {
				nav_workSearch.setVisible(false);
				nav_inception.setVisible(false);
				nav_estimations_count.setVisible(false);
				nav_admin_sanction_count.setVisible(false);
				nav_technical_sanction.setVisible(false);
				nav_procurements_count.setVisible(false);
				nav_technical_eve_count.setVisible(false);
				nav_financial_bid_count.setVisible(false);
				nav_nomination_count.setVisible(false);
				nav_checkMeasure.setVisible(false);
				nav_drafts.setVisible(false);
				nav_outbox.setVisible(false);
				nav_sentRecords.setVisible(false);
				nav_analytics.setVisible(false);
				nav_detailed_estimations.setVisible(false);
				nav_visualisation.setVisible(false);
				nav_ipwa.setVisible(false);
				nav_loa.setVisible(false);
				nav_ready_for_loa.setVisible(false);
				nav_work_order.setVisible(false);
				nav_requisition.setVisible(false);
				nav_iwa.setVisible(false);



				for (PermissionEntityNew permissionEntityNew : permissionEntities) {
					switch (permissionEntityNew.getPermission()) {
						case Utils.PERMISSION_MOB_WORK_SEARCH_LIST:
							nav_workSearch.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_WORKS_LIST:
							nav_works_list.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_INCEPTION_LIST:
							nav_inception.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_ESTI_LIST:
							nav_estimations_count.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_ASN_LIST:
							nav_admin_sanction_count.setVisible(Utils.isEnabled(context, Utils.MODULES.ASN));
							break;

						case Utils.PERMISSION_MOB_TSN_LIST:
							nav_technical_sanction.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_PROCUREMENT_LIST:
							nav_procurements_count.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_TES_LIST:
							nav_technical_eve_count.setVisible(true);

							break;
						case Utils.PERMISSION_MOB_FB_LIST:
							nav_financial_bid_count.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_NOMINATION_LIST:
							nav_nomination_count.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_LOA_LIST:
							nav_loa.setVisible(true);
							nav_ready_for_loa.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_WO_LIST:
							nav_work_order.setVisible(Utils.isEnabled(context, Utils.MODULES.WO));
							break;
						case Utils.PERMISSION_MOB_CHECKMEASURE_LIST:
							nav_checkMeasure.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_DRAFTS_LIST:
							nav_drafts.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_OUTBOX_LIST:
							nav_outbox.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_SENT_RECORDS_LIST:
							nav_sentRecords.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_ANALYTICS:
							nav_analytics.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_VISUALIZATION:
							nav_visualisation.setVisible(true);
							break;

						case Utils.PERMISSION_MOB_REQUISITION_LIST:
						case Utils.PERMISSION_MOB_IPWA_LIST:
							if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
								nav_requisition.setVisible(true);
								nav_ipwa.setVisible(false);

							} else {
								nav_ipwa.setVisible(Utils.isEnabled(context, Utils.MODULES.IPWA));
								nav_requisition.setVisible(false);

							}
							break;
						case Utils.PERMISSION_MOB_UDASN_LIST:
							nav_iwa.setVisible(Utils.isEnabled(context, Utils.MODULES.UDASN));
							break;


					}

				}


			} catch (Exception e) {
				Log.e(Utils.EXCEPTION,e.toString());
			}
		} else {
			nav_workSearch.setVisible(false);
			nav_inception.setVisible(false);
			nav_estimations_count.setVisible(false);
			nav_admin_sanction_count.setVisible(false);
			nav_technical_sanction.setVisible(false);
			nav_procurements_count.setVisible(false);
			nav_technical_eve_count.setVisible(false);
			nav_financial_bid_count.setVisible(false);
			nav_nomination_count.setVisible(false);
			nav_checkMeasure.setVisible(false);
			nav_drafts.setVisible(false);
			nav_outbox.setVisible(false);
			nav_sentRecords.setVisible(false);
			nav_analytics.setVisible(false);
			nav_detailed_estimations.setVisible(false);
			nav_visualisation.setVisible(false);
			nav_ipwa.setVisible(false);
			nav_loa.setVisible(false);
			nav_ready_for_loa.setVisible(false);
            nav_work_order.setVisible(false);
            nav_iwa.setVisible(false);

			if (Utils.getPermission2(context,Utils.PERMISSION_MOB_REQUISITION_LIST)&&
					SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
				nav_requisition.setVisible(true);
			} else {
				{
					nav_requisition.setVisible(false);

				}
			}
		}

		DisplayMetrics displayMetrics = new DisplayMetrics();
		WindowManager windowmanager = (WindowManager) getApplicationContext().getSystemService(Context.WINDOW_SERVICE);
		windowmanager.getDefaultDisplay().getMetrics(displayMetrics);
	}

	/**
	 * Gets mbook records list.
	 *
	 * @param position the position
	 * @return the mbook records list
	 */
	public MBookRecordsViewEntity getMbookRecordsList(int position) {
		if (mbookRecordsList != null && mbookRecordsList.size() > position) {
			return mbookRecordsList.get(position);
		} else {
			return null;
		}
	}

	/**
	 * Sets mbook records list.
	 *
	 * @param mbookRecordsEntity the mbook records entity
	 */
	public void setMbookRecordsList(MBookRecordsViewEntity mbookRecordsEntity) {
		if (mbookRecordsList == null) {
			mbookRecordsList = new ArrayList<>();
		}
		mbookRecordsList.add(mbookRecordsEntity);
	}

	/**
	 * Gets mbook test check details.
	 *
	 * @param position the position
	 * @return the mbook test check details
	 */
	public MBookRecordingEntity getMbookTestCheckDetails(int position) {
		if (mbookTestCheckList != null && mbookTestCheckList.size() > position) {
			return mbookTestCheckList.get(position);
		} else {
			return null;
		}
	}

	/**
	 * Gets mbook test check list.
	 *
	 * @return the mbook test check list
	 */
	public List<MBookRecordingEntity> getMbookTestCheckList() {
		return mbookTestCheckList;
	}

	/**
	 * Sets mbook test check list.
	 *
	 * @param mbookTestCheckList the mbook test check list
	 */
	public void setMbookTestCheckList(List<MBookRecordingEntity> mbookTestCheckList) {
		this.mbookTestCheckList = mbookTestCheckList;
	}

	/**
	 * Gets dpr form entity list.
	 *
	 * @return the dpr form entity list
	 */
	public List<DPRFormEntity> getDprFormEntityList() {
		return dprFormEntityList;
	}

	/**
	 * Sets dpr form entity list.
	 *
	 * @param dprFormEntityList the dpr form entity list
	 */
	public void setDprFormEntityList(List<DPRFormEntity> dprFormEntityList) {
		this.dprFormEntityList = dprFormEntityList;
	}

	/**
	 * Gets all stages work wincode.
	 *
	 * @return the all stages work wincode
	 */
	public String getAllStagesWorkWincode() {
		return allStagesWorkWincode;
	}

	/**
	 * Sets all stages work wincode.
	 *
	 * @param allStagesWorkWincode the all stages work wincode
	 */
	public void setAllStagesWorkWincode(String allStagesWorkWincode) {
		this.allStagesWorkWincode = allStagesWorkWincode;
	}

	/**
	 * Gets page no.
	 *
	 * @return the page no
	 */
	public int getPageNo() {
		return pageNo;
	}

	/**
	 * Sets page no.
	 *
	 * @param pageNo the page no
	 */
	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}

	/**
	 * Gets folder id.
	 *
	 * @return the folder id
	 */
	public String getFolderId() {
		return folderId;
	}

	/**
	 * Sets folder id.
	 *
	 * @param folderId the folder id
	 */
	public void setFolderId(String folderId) {
		this.folderId = folderId;
	}

	/**
	 * Gets type.
	 *
	 * @return the type
	 */
	public int getType() {
		return type;
	}

	/**
	 * Sets type.
	 *
	 * @param type the type
	 */
	public void setType(int type) {
		this.type = type;
	}

	/**
	 * Is procurement created boolean.
	 *
	 * @return the boolean
	 */
	public boolean isProcurementCreated() {
		return isProcurementCreated;
	}

	/**
	 * Sets procurement created.
	 *
	 * @param procurementCreated the procurement created
	 */
	public void setProcurementCreated(boolean procurementCreated) {
		isProcurementCreated = procurementCreated;
	}

	/**
	 * Gets mbook reference number.
	 *
	 * @return the mbook reference number
	 */
	public String getMbookReferenceNumber() {
		return mbookReferenceNumber;
	}

	/**
	 * Sets mbook reference number.
	 *
	 * @param mbookReferenceNumber the mbook reference number
	 */
	public void setMbookReferenceNumber(String mbookReferenceNumber) {
		this.mbookReferenceNumber = mbookReferenceNumber;
	}

	/**
	 * Gets hierarchy level.
	 *
	 * @return the hierarchy level
	 */
	public int getHierarchyLevel() {
		return hierarchyLevel;
	}

	/**
	 * Sets hierarchy level.
	 *
	 * @param hierarchyLevel the hierarchy level
	 */
	public void setHierarchyLevel(int hierarchyLevel) {
		this.hierarchyLevel = hierarchyLevel;
	}

	/**
	 * Is financial bid stage completed boolean.
	 *
	 * @return the boolean
	 */
	public boolean isFinancialBidStageCompleted() {
		return isFinancialBidStageCompleted;
	}

	/**
	 * Sets financial bid stage completed.
	 *
	 * @param financialBidStageCompleted the financial bid stage completed
	 */
	public void setFinancialBidStageCompleted(boolean financialBidStageCompleted) {
		isFinancialBidStageCompleted = financialBidStageCompleted;
	}

	/**
	 * Is technical evalution stage completed boolean.
	 *
	 * @return the boolean
	 */
	public boolean isTechnicalEvalutionStageCompleted() {
		return isTechnicalEvalutionStageCompleted;
	}

	/**
	 * Sets technical evalution stage completed.
	 *
	 * @param technicalEvalutionStageCompleted the technical evalution stage completed
	 */
	public void setTechnicalEvalutionStageCompleted(boolean technicalEvalutionStageCompleted) {
		isTechnicalEvalutionStageCompleted = technicalEvalutionStageCompleted;
	}

	/**
	 * Is sent for financial bid approval boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSentForFinancialBidApproval() {
		return isSentForFinancialBidApproval;
	}

	/**
	 * Sets sent for financial bid approval.
	 *
	 * @param sentForFinancialBidApproval the sent for financial bid approval
	 */
	public void setSentForFinancialBidApproval(boolean sentForFinancialBidApproval) {
		isSentForFinancialBidApproval = sentForFinancialBidApproval;
	}

	/**
	 * Is sent for technical evalution approval boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSentForTechnicalEvalutionApproval() {
		return isSentForTechnicalEvalutionApproval;
	}

	/**
	 * Sets sent for technical evalution approval.
	 *
	 * @param sentForTechnicalEvalutionApproval the sent for technical evalution approval
	 */
	public void setSentForTechnicalEvalutionApproval(boolean sentForTechnicalEvalutionApproval) {
		isSentForTechnicalEvalutionApproval = sentForTechnicalEvalutionApproval;
	}

	/**
	 * Is sent for nomination approval boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSentForNominationApproval() {
		return isSentForNominationApproval;
	}

	/**
	 * Sets sent for nomination approval.
	 *
	 * @param sentForNominationApproval the sent for nomination approval
	 */
	public void setSentForNominationApproval(boolean sentForNominationApproval) {
		isSentForNominationApproval = sentForNominationApproval;
	}

	/**
	 * Gets reference number.
	 *
	 * @return the reference number
	 */
	public String getReferenceNumber() {
		return referenceNumber;
	}

	/**
	 * Sets reference number.
	 *
	 * @param referenceNumber the reference number
	 */
	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	/**
	 * Is has recall history boolean.
	 *
	 * @return the boolean
	 */
	public boolean isHasRecallHistory() {
		return isHasRecallHistory;
	}

	/**
	 * Sets has recall history.
	 *
	 * @param hasRecallHistory the has recall history
	 */
	public void setHasRecallHistory(boolean hasRecallHistory) {
		isHasRecallHistory = hasRecallHistory;
	}

	/**
	 * Gets agreement amount.
	 *
	 * @return the agreement amount
	 */
	public double getAgreementAmount() {
		return agreementAmount;
	}

	/**
	 * Sets agreement amount.
	 *
	 * @param agreementAmount the agreement amount
	 */
	public void setAgreementAmount(double agreementAmount) {
		this.agreementAmount = agreementAmount;
	}

	/**
	 * Gets estimated amount.
	 *
	 * @return the estimated amount
	 */
	public double getEstimatedAmount() {
		return estimatedAmount;
	}

	/**
	 * Sets estimated amount.
	 *
	 * @param estimatedAmount the estimated amount
	 */
	public void setEstimatedAmount(double estimatedAmount) {
		this.estimatedAmount = estimatedAmount;
	}

	/**
	 * Is auto saved boolean.
	 *
	 * @return the boolean
	 */
	public boolean isAutoSaved() {
		return isAutoSaved;
	}

	/**
	 * Sets auto saved.
	 *
	 * @param autoSaved the auto saved
	 */
	public void setAutoSaved(boolean autoSaved) {
		isAutoSaved = autoSaved;
	}

	/**
	 * Is recalled for tender boolean.
	 *
	 * @return the boolean
	 */
	public boolean isRecalledForTender() {
		return isRecalledForTender;
	}

	/**
	 * Sets recalled for tender.
	 *
	 * @param recalledForTender the recalled for tender
	 */
	public void setRecalledForTender(boolean recalledForTender) {
		isRecalledForTender = recalledForTender;
	}

	/**
	 * Gets type of cover.
	 *
	 * @return the type of cover
	 */
	public int getTypeOfCover() {
		return typeOfCover;
	}

	/**
	 * Sets type of cover.
	 *
	 * @param typeOfCover the type of cover
	 */
	public void setTypeOfCover(int typeOfCover) {
		this.typeOfCover = typeOfCover;
	}

	/**
	 * Gets contractor selection process entities.
	 *
	 * @return the contractor selection process entities
	 */
	public ArrayList<FinancialBidContractorEntity> getContractorSelectionProcessEntities() {
		return contractorSelectionProcessEntities;
	}

	/**
	 * Sets contractor selection process entities.
	 *
	 * @param contractorSelectionProcessEntities the contractor selection process entities
	 */
	public void setContractorSelectionProcessEntities(ArrayList<FinancialBidContractorEntity> contractorSelectionProcessEntities) {
		this.contractorSelectionProcessEntities = contractorSelectionProcessEntities;
	}

	/**
	 * Is otp verified boolean.
	 *
	 * @return the boolean
	 */
	public boolean isOtpVerified() {
		return isOtpVerified;
	}

	/**
	 * Sets otp verified.
	 *
	 * @param otpVerified the otp verified
	 */
	public void setOtpVerified(boolean otpVerified) {
		isOtpVerified = otpVerified;
	}

	/**
	 * Is detailed estimate uploaded boolean.
	 *̥
	 * @return the boolean
	 */
	public boolean isDetailedEstimateUploaded() {
		return areDEFileUpoladed;
	}

	/**
	 * Sets detailed estimate uploaded.
	 *
	 * @param detailedEstimateUploaded the detailed estimate uploaded
	 */
	public void setDetailedEstimateUploaded(boolean detailedEstimateUploaded) {
		areDEFileUpoladed = detailedEstimateUploaded;
	}

	/**
	 * Is from more screen boolean.
	 *
	 * @return the boolean
	 */
	public boolean isFromMoreScreen() {
		return isFromMoreScreen;
	}

	/**
	 * Sets from more screen.
	 *
	 * @param fromMoreScreen the from more screen
	 */
	public void setFromMoreScreen(boolean fromMoreScreen) {
		isFromMoreScreen = fromMoreScreen;
	}

	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {

		super.onActivityResult(requestCode, resultCode, data);
		if (requestCode == UPDATE_REQUEST_CODE) {
			if (resultCode != RESULT_OK) {
				// If the update is cancelled or fails, show the dialog again
				showUpdateDialog();
			}
		}
		if (SPHelper.getApprovalType(MainActivity.this).equals("1")) {
			ApprovalFlowHelper.activityResult(requestCode, resultCode, data);
		} else {
			CreateApprovalFlowHelper.activityResult(requestCode, resultCode, data);

		}

	}

	/**
	 * Sets drawer width.
	 */
	public void setDrawerWidth() {
		int screenSize = getResources().getConfiguration().screenLayout &
				Configuration.SCREENLAYOUT_SIZE_MASK;

		String toastMsg;
		switch (screenSize) {
			case Configuration.SCREENLAYOUT_SIZE_LARGE:
				toastMsg = "Large screen";
				break;
			case Configuration.SCREENLAYOUT_SIZE_NORMAL:
				toastMsg = "Normal screen";
				break;
			case Configuration.SCREENLAYOUT_SIZE_SMALL:
				toastMsg = "Small screen";
				break;
			default:
				toastMsg = "Screen size is neither large, normal or small";
		}
	}

	@Override
	public void sendUrl(String url) {

	}

	@Override
	public void backPress() {

	}

	/**
	 * The type Error dialog fragment.
	 */
// Define a DialogFragment that displays the error dialog
	public static class ErrorDialogFragment extends DialogFragment {
		// Global field to contain the error dialog
		private Dialog mDialog;

		/**
		 * Instantiates a new Error dialog fragment.
		 */
// Default constructor. Sets the dialog field to null
		public ErrorDialogFragment() {
			super();
			mDialog = null;
		}

		/**
		 * Sets dialog.
		 *
		 * @param dialog the dialog
		 */
// Set the dialog to display
		public void setDialog(Dialog dialog) {
			mDialog = dialog;
		}

		// Return a Dialog to the DialogFragment.
		@Override
		public Dialog onCreateDialog(Bundle savedInstanceState) {
			return mDialog;
		}
	}

	private class GetUserProfileTask extends AsyncTask<Void, Void, Void> {
		private LoginResponseEntity loginResponseEntity;

		@Override
		protected Void doInBackground(Void... params) {
			HttpHelper netHelper = new HttpHelper(MainActivity.this);
			loginResponseEntity = netHelper.getUserProfile();
			return null;
		}

		@Override
		protected void onPostExecute(Void aVoid) {
			super.onPostExecute(aVoid);
			SharedPreferences preferences = GCMPreferencesUtils.getGCMPreferences(MainActivity.this);
			SharedPreferences.Editor editor = preferences.edit();
			editor.putString(getString(R.string.pref_login_details), new Gson().toJson(loginResponseEntity));
			editor.apply();
		}
	}

	/**
	 * Cliear filter data.
	 */
	public void cliearFilterData(){
		((MainActivity)context).setSender(null);
		((MainActivity)context).setReceiver(null);
		((MainActivity)context).setStatus(null);
		((MainActivity)context).setClientCode(null);
		((MainActivity)context).setUlbCode(null);
		((MainActivity)context).setSearchValue(null);
		((MainActivity)context).setApiFilterApplied(false);
		Log.e("filterApplied12",isFilterApplied+"");

	}
	private  IWATSNEntity iWATSNDTO;
	public void setIWATSNDTO(String number,double amount,String csor,double plinthArea){
		iWATSNDTO=new IWATSNEntity();
		iWATSNDTO.setTechnicalSanctionAmount(amount);
		iWATSNDTO.setTechnicalSanctionNumber(number);
		iWATSNDTO.setCssr(csor);
		iWATSNDTO.setPlinthArea(plinthArea);

	}
	public IWATSNEntity getiWATSNDTO(){
		return iWATSNDTO;
	}

	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	private String moduleName;

	public boolean isRequired() {
		return isRequired;
	}

	public void setRequired(boolean required) {
		isRequired = required;
	}

	private boolean isRequired;

	private void updateApp() {
		AppUpdateManager appUpdateManager = AppUpdateManagerFactory.create(context);

		Task<AppUpdateInfo> appUpdateInfoTask = appUpdateManager.getAppUpdateInfo();

		// Checks that the platform will allow the specified type of update.
		appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
			if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
					&& appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)) {
				// Request the update.
				if (isUpdateNeeded(appUpdateInfo.availableVersionCode())) {
					showUpdateDialog();
				}else{
					alertDialog.dismiss();
				}
			}
		});

		appUpdateInfoTask.addOnFailureListener(e -> {
			Log.e("UpdateInfoFailure", e.getMessage(), e);
		});
	}

	private boolean isUpdateNeeded(long playStoreVersionCode) {
		try {
			PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
			int currentVersionCode = packageInfo.versionCode;

			return currentVersionCode < playStoreVersionCode;
		} catch (PackageManager.NameNotFoundException e) {
			// Handle the exception if necessary
			return false;
		}
	}

	private void showUpdateDialog() {
		android.view.ContextThemeWrapper ctw = new android.view.ContextThemeWrapper(this, R.style.Theme_AppCompat_Light_NoActionBar_FullScreen);
		final AlertDialog.Builder alertDialog = new AlertDialog.Builder(ctw);
		alertDialog.setTitle("Update Available");
		alertDialog.setCancelable(false);
		alertDialog.setMessage(getString(R.string.app_name) + " recommends updating to the latest version for seamless & enhanced performance of the app.");
		alertDialog.setPositiveButton("Update", (dialogInterface, i) -> {
			try {
				// Start the update
				startAppUpdate();
			} catch (Exception e) {
				Log.e("UpdateException", e.getMessage(), e);
			}
		});
		alertDialog.show();
	}

	private void startAppUpdate() {
		AppUpdateManager appUpdateManager = AppUpdateManagerFactory.create(context);

		Task<AppUpdateInfo> appUpdateInfoTask = appUpdateManager.getAppUpdateInfo();

		appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
			try {
				appUpdateManager.startUpdateFlowForResult(
						appUpdateInfo,
						AppUpdateType.IMMEDIATE,
						this,
						UPDATE_REQUEST_CODE);
			} catch (IntentSender.SendIntentException e) {
				Log.e("UpdateIntentException", e.getMessage(), e);
			}
		});
	}
}