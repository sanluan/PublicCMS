package com.publiccms.logic.service.sys;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import com.publiccms.common.base.BaseService;
import com.publiccms.common.tools.CommonUtils;
import com.publiccms.entities.sys.SysLock;
import com.publiccms.logic.dao.sys.SysLockDao;

/**
 *
 * SysLockService
 * 
 */
@Service
@Transactional
public class SysLockService extends BaseService<SysLock> {

    /**
     * @return list of site id
     */
    public List<Short> getSiteIdList() {
        return dao.getSiteIdList();
    }

    /**
     * @param siteId
     * @param itemType
     * @param excludeItemTypes
     * @param createDate
     * @return number of data deleted
     */
    public int delete(short siteId, String itemType, String[] excludeItemTypes, Date createDate) {
        return dao.delete(siteId, new String[] { itemType }, excludeItemTypes, createDate);
    }

    /**
     * @param siteId
     * @param itemTypes
     * @param excludeItemTypes
     * @param createDate
     * @return number of data deleted
     */
    public int deleteByItemTypes(short siteId, String[] itemTypes, String[] excludeItemTypes, Date createDate) {
        return dao.delete(siteId, itemTypes, excludeItemTypes, createDate);
    }

    /**
     * @param id
     * @param counter
     * @return entity
     */
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public SysLock updateCount(Serializable id, int counter) {
        SysLock entity = getEntity(id);
        if (null != entity) {
            entity.setCount(entity.getCount() + counter);
            entity.setUpdateDate(CommonUtils.now());
        }
        return entity;
    }

    /**
     * @param id
     * @param count
     * @param userId
     * @return entity
     */
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public SysLock updateCreateDate(Serializable id, int count, Long userId) {
        SysLock entity = getEntity(id);
        if (null != entity) {
            entity.setCreateDate(CommonUtils.now());
            entity.setUserId(userId);
            entity.setCount(count);
            entity.setUpdateDate(CommonUtils.now());
        }
        return entity;
    }

    @Resource
    private SysLockDao dao;
}