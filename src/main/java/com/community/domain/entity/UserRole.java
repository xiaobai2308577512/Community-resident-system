package com.community.domain.entity;

public enum UserRole {
    /** 超级管理员：用户与全部业务 */
    SUPER_ADMIN,
    /** 社区管理员：除系统用户管理外的全部业务 */
    COMMUNITY_ADMIN,
    /** 网格员：登记、查询、部分维护，不可删居民/删公告/管用户 */
    GRID_WORKER
}
