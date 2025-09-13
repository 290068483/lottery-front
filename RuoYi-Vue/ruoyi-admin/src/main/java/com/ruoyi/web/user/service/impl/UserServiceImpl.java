package com.ruoyi.web.user.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.web.user.domain.Lottery3dOrder;
import com.ruoyi.web.user.mapper.UserMapper;
import com.ruoyi.web.user.domain.User;
import com.ruoyi.web.user.service.IUserService;

/**
 * userService业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class UserServiceImpl implements IUserService 
{
    @Autowired
    private UserMapper userMapper;

    /**
     * 查询user
     * 
     * @param id user主键
     * @return user
     */
    @Override
    public User selectUserById(Long id)
    {
        return userMapper.selectUserById(id);
    }

    /**
     * 查询user列表
     * 
     * @param user user
     * @return user
     */
    @Override
    public List<User> selectUserList(User user)
    {
        return userMapper.selectUserList(user);
    }

    /**
     * 新增user
     * 
     * @param user user
     * @return 结果
     */
    @Transactional
    @Override
    public int insertUser(User user)
    {
        user.setCreateTime(DateUtils.getNowDate());
        int rows = userMapper.insertUser(user);
        insertLottery3dOrder(user);
        return rows;
    }

    /**
     * 修改user
     * 
     * @param user user
     * @return 结果
     */
    @Transactional
    @Override
    public int updateUser(User user)
    {
        user.setUpdateTime(DateUtils.getNowDate());
        userMapper.deleteLottery3dOrderByUserId(user.getId());
        insertLottery3dOrder(user);
        return userMapper.updateUser(user);
    }

    /**
     * 批量删除user
     * 
     * @param ids 需要删除的user主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteUserByIds(Long[] ids)
    {
        userMapper.deleteLottery3dOrderByUserIds(ids);
        return userMapper.deleteUserByIds(ids);
    }

    /**
     * 删除user信息
     * 
     * @param id user主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteUserById(Long id)
    {
        userMapper.deleteLottery3dOrderByUserId(id);
        return userMapper.deleteUserById(id);
    }

    /**
     * 新增order信息
     * 
     * @param user user对象
     */
    public void insertLottery3dOrder(User user)
    {
        List<Lottery3dOrder> lottery3dOrderList = user.getLottery3dOrderList();
        Long id = user.getId();
        if (StringUtils.isNotNull(lottery3dOrderList))
        {
            List<Lottery3dOrder> list = new ArrayList<Lottery3dOrder>();
            for (Lottery3dOrder lottery3dOrder : lottery3dOrderList)
            {
                lottery3dOrder.setUserId(id);
                list.add(lottery3dOrder);
            }
            if (list.size() > 0)
            {
                userMapper.batchLottery3dOrder(list);
            }
        }
    }
}
