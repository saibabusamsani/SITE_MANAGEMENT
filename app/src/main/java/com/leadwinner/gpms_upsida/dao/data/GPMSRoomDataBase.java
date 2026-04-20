package com.leadwinner.gpms_upsida.dao.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.AdhocDeviationDAONewRoom;
import com.leadwinner.gpms_upsida.dao.BOQMeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AddedToWatchlistRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocBOQMeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocMBookImagesDAONewRooom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AdhocMBookRecordingDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.AreaDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.BOQRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ClientRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ContractorRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.DelayReasonsRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.DraftCommentsDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.FieldReportRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.FunctionariesDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionDraftDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionImagesRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.InceptionLocationRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.IpwaListRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookHierarchyRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookImagesDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookRecordingRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MBookRecordingRoomDAONew;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MainCategoryDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MileStoneDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneBOQDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneChecklistDaoRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionChecklistDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneInspectionImagesDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.MilestoneReadStatusDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ModeOfAllotementRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocBOQMeasurementRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocDeviationDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMBookImagesDAONewRoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMBookImagesRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialAdhocMeasurementRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.PartialMBookImagesRoomDAONew;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCChecklistDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionChecklistDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionDocumentDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.QCInspectionImageDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.RequisitionDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.RequisitionFunctinariesDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SMSDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SMSDeliveryRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.SchemesRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.ULBDAORoom;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.UnapprovedBOQRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.UomRoomDao;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkFunctonariesRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkRoomDAO;
import com.leadwinner.gpms_upsida.dao.InterfaceDAO.WorkStageRoomDao;
import com.leadwinner.gpms_upsida.dao.MeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.PartialBOQMeasurementDAONewRoom;
import com.leadwinner.gpms_upsida.dao.PartialDeviationDAONewRoom;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONewRoom;
import com.leadwinner.gpms_upsida.dao.PartialMeasurementDAORoom;
import com.leadwinner.gpms_upsida.dao.TypeConvetors.ArrayListToStringTypeConvetor;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAORoom;
import com.leadwinner.gpms_upsida.dao.entity.AddedToWatchlistRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.AdhocBOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.AdhocDeviationEntity;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookImagesEntity;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMeasurementDAORoom;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.AreaEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.BoqMeasurementRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.ClientEntity;
import com.leadwinner.gpms_upsida.dao.entity.ClientRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.ContractorRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.DelayReasonListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DraftCommentsEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionaryRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.IPWAListRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.Images;
import com.leadwinner.gpms_upsida.dao.entity.InceptionImagesRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookHierarchyRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookImagesEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MileStonesReadStatusRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneBoqQuantityEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionImagesEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.ModeOfAllotmentRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocBOQMeasurementRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocDeviationRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookImagesRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookRecordingRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMeasurementRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialBOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialDeviationEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialMBookImageRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialMBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionFunctinariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSDeliveryRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.SchemeRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnapprovedRoomBOQ;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.dao.entity.UomRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.WardDAO;
import com.leadwinner.gpms_upsida.dao.entity.WardEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkFunctinariesRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkStageEntity;

@Database(entities = {WardEntity.class, QCChecklistEntity.class,
        MainCategoryEntity.class, WorkInceptionEntity.class,
        InceptionLocationEntity.class, Images.class, DPRFormEntity.class, QCInspectionEntity.class,
        ImageEntity.class, QCInspectionDocumentEntity.class, QCInspectionChecklistEntity.class,
        QCInspectionImageEntity.class,
        MilestoneChecklistEntity.class, ClientEntity.class, MilestoneEntity.class, MilestoneBoqQuantityEntity.class,
        DPRImageEntity.class, DelayReasonListEntity.class, ULBEntity.class, RequisitionFunctinariesEntity.class,
        MilestoneInspectionImagesEntity.class,
        MilestoneInspectionChecklistEntity.class,
        AdhocMBookImagesEntity.class,
        UnreadCountForAllEntity.class, BOQRoomEntity.class,
        PartialAdhocMBookImagesRoomEntity.class, AdhocDeviationEntity.class,
        AdhocMBookRecordingEntity.class, AdhocBOQMeasurementEntity.class,
        MbookImagesEntity.class,
        PartialDeviationEntity.class, PartialMeasurementEntity.class, PartialBOQMeasurementEntity.class,
        DraftCommentsEntity.class, AdhocMeasurementEntity.class,
        PartialAdhocBOQMeasurementRoomEntity.class,
        PartialAdhocMeasurementRoomEntity.class, InceptionLocationRoomEntity.class, InceptionImagesRoomEntity.class,
        AreaEntity.class,
        PartialMBookRecordingEntity.class, SMSRoomEntity.class, QCChecklistRoomEntity.class,
        PartialAdhocDeviationRoomEntity.class, WorkFunctinariesRoomEntity.class, ModeOfAllotmentRoomEntity.class, WorkRoomEntity.class,
        MbookRecordingRoomEntity.class, MeasurementRoomEntity.class, FunctionaryRoomEntity.class, AddedToWatchlistRoomEntity.class,
        MBookHierarchyRoomEntity.class, UomRoomEntity.class, UnapprovedRoomBOQ.class, ContractorRoomEntity.class,
        WorkStageEntity.class, IPWAListRoomEntity.class, ClientRoomEntity.class, SchemeRoomEntity.class, PartialMBookImageRoomEntity.class,
        RequisitionRoomEntity.class, PartialAdhocMBookRecordingRoomEntity.class, MilestoneInspectionRoomEntity.class,
        BoqMeasurementRoomEntity.class, MileStonesReadStatusRoomEntity.class, SMSDeliveryRoomEntity.class},
        version = 1, exportSchema = false)

@TypeConverters({ArrayListToStringTypeConvetor.class})
public abstract class GPMSRoomDataBase extends RoomDatabase {

    private static volatile GPMSRoomDataBase INSTANCE;

    public static GPMSRoomDataBase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (GPMSRoomDataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context, GPMSRoomDataBase.class, context.getString(R.string.room_data_base_name)).allowMainThreadQueries().build();
                }
            }
        }
        return INSTANCE;
    }

    public abstract WardDAO wardDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract MainCategoryDAO mainCategoryDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract InceptionDraftDAORoom inceptionDraftDAORoom();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract FieldReportRoomDAO filedReportRoomDataBase();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract DelayReasonsRoomDAO delayReasonsRoomDAO();

    public abstract QCChecklistDAORoom qcChecklistDAORoom();

    public abstract QCInspectionDAORoom qcInspectionDAORoom();

    public abstract QCInspectionImageDAORoom qcInspectionImageDAORoom();

    public abstract QCInspectionDocumentDAORoom qcInspectionDocumentDAORoom();

    public abstract QCInspectionChecklistDAORoom qcInspectionChecklistDAORoom();

    public abstract MilestoneInspectionDAORoom milestoneInspectionDAORoom();

    public abstract MilestoneInspectionImagesDAORoom milestoneInspectionImagesDAORoom();

    public abstract MilestoneInspectionChecklistDAORoom milestoneInspectionChecklistDAORoom();

    public abstract AdhocMBookRecordingDAONewRoom adhocMBookRecordingDAONewRoom();

    public abstract AdhocBOQMeasurementDAONewRoom adhocBOQMeasurementDAONewRoom();

    public abstract MBookImagesDAONewRoom mBookImagesDAONewRoom();

    public abstract MilestoneReadStatusDAORoom milestoneReadStatusDAORoom();

    public abstract SMSDAORoom smsdaoRoom();

    public abstract AreaDAORoom areaDAORoom();

    public abstract PartialAdhocMBookImagesDAONewRoom partialAdhocMBookImagesDAONewRoom();

    public abstract PartialAdhocDeviationDAONewRoom partialAdhocDeviationDAONewRoom();

    public abstract AdhocMBookImagesDAONewRooom adhocMBookImagesDAONewRooom();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract WorkFunctonariesRoomDAO workFunctionariesDao();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract WorkRoomDAO workDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract ModeOfAllotementRoomDAO modeOfAllotementRoomDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract SchemesRoomDao schemesRoomDao();

    public abstract MilestoneChecklistDaoRoom milestoneChecklistDaoRoom();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract ClientRoomDao clientRoomDao();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract IpwaListRoomDao ipwaListRoomDao();

    public abstract MileStoneDAORoom mileStoneDAORoom();

    public abstract MilestoneBOQDAORoom milestoneBOQDAORoom();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract WorkStageRoomDao workStageRoomDao();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract ContractorRoomDAO contractorRoomDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract UnapprovedBOQRoomDAO unapprovedBOQRoomDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract UomRoomDao uomRoomDao();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract MBookHierarchyRoomDAO mBookHierarchyDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract MBookRecordingRoomDAO mBookRecordingDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract PartialAdhocMBookImagesRoomDAO partialAdhocMBookImagesDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract PartialAdhocBOQMeasurementRoomDAO partialAdhocBOQMeasurementRDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract PartialAdhocMeasurementRoomDAO partialAdhocMeasurementDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract InceptionLocationRoomDAO inceptionLocationDAO();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract AddedToWatchlistRoomDao addedToWatchlistRoomDao();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract InceptionImagesRoomDAO inceptionImagesDAO();



    public abstract ULBDAORoom ulbdaoRoom();


    public abstract RequisitionFunctinariesDAORoom requisitionFunctinariesDAORoom();

    public abstract RequisitionDAORoom requisitionDAORoom();

    public abstract DraftCommentsDAORoom draftCommentsDAORoom();

    public abstract FunctionariesDAORoom functionariesDAORoom();

    public abstract MeasurementDAONewRoom measurementDAONewRoom();

    public abstract BOQMeasurementDAONewRoom boqMeasurementDAONewRoom();

    public abstract AdhocMeasurementDAORoom adhocMeasurementDAORoom();

    public abstract AdhocDeviationDAONewRoom adhocDeviationDAONewRoom();

    public abstract PartialDeviationDAONewRoom partialDeviationDAONewRoom();

    public abstract PartialMeasurementDAORoom partialMeasurementDAORoom();

    public abstract PartialBOQMeasurementDAONewRoom partialBOQMeasurementDAONewRoom();


//    public abstract MilestoneReadStatusDAORoom milestoneReadStatusDAORoom();

    public abstract PartialMBookRecordingDAONewRoom partialMBookRecordingDAONewRoom();

    public abstract UnreadCountDAORoom unreadCountDAORoom();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract MBookRecordingRoomDAONew mBookRecordingRoomDAONew();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract BOQRoomDao boqRoomDao();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract PartialMBookImagesRoomDAONew partialMBookImagesRoomDAONew();

    @TypeConverters({ArrayListToStringTypeConvetor.class})
    public abstract SMSDeliveryRoomDAO smsDeliveryRoomDAO();
}
