package com.ruoyi.web.user.mapper;

import java.util.List;
import com.ruoyi.web.user.domain.User;
import com.ruoyi.web.user.domain.Lottery3dOrder;

/**
 * userMapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface UserMapper 
{
    /**
     * 查询user
     * 
     * @param id user主键
     * @return user
     */
    public User selectUserById(Long id);

    /**
     * 查询user列表
     * 
     * @param user user
     * @return user集合
     */
    public List<User> selectUserList(User user);

    /**
     * 新增user
     * 
     * @param user user
     * @return 结果
     */
    public int insertUser(User user);

    /**
     * 修改user
     * 
     * @param user user
     * @return 结果
     */
    public int updateUser(User user);

    /**
     * 删除user
     * 
     * @param id user主键
     * @return 结果
     */
    public int deleteUserById(Long id);

    /**
     * 批量删除user
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserByIds(Long[] ids);

    /**
     * 批量删除order
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLottery3dOrderByUserIds(Long[] ids);
    
    /**
     * 批量新增order
     * 
     * @param lottery3dOrderList order列表
     * @return 结果
     */
    public int batchLottery3dOrder(List<Lottery3dOrder> lottery3dOrderList);
    

    /**
     * 通过user主键删除order信息
     * 
     * @param id userID
     * @return 结果
     */
    public int deleteLottery3dOrderByUserId(Long id);
}
