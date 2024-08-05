//package com.sn.platform.module.infra.convert.fileslice;
//
//import com.sn.platform.framework.common.pojo.PageResult;
//import com.sn.platform.module.infra.controller.admin.fileslice.vo.*;
//import com.sn.platform.module.infra.dal.dataobject.fileslice.FileSliceDO;
//import org.mapstruct.Mapper;
//import org.mapstruct.factory.Mappers;
//
//import java.util.List;
//
///**
// * 分片文件 Convert
// *
// * @author 超级管理员
// */
//@Mapper
//public interface FileSliceConvert {
//
//    FileSliceConvert INSTANCE = Mappers.getMapper(FileSliceConvert.class);
//
//    FileSliceDO convert(FileSliceCreateReqVO bean);
//
//    FileSliceDO convert(FileSliceUpdateReqVO bean);
//
//    FileSliceRespVO convert(FileSliceDO bean);
//
//    List<FileSliceRespVO> convertList(List<FileSliceDO> list);
//
//    PageResult<FileSliceRespVO> convertPage(PageResult<FileSliceDO> page);
//
//    List<FileSliceExcelVO> convertList02(List<FileSliceDO> list);
//
//}
