/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author XndySxnchez
 */
@Entity
@Table(name = "acl_login", schema = EsquemaConfig.APP1)
public class AclLogin implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id")
    private Long id;
    @Column(name = "ip_user_session")
    private String ipUserSession;
    @Column(name = "fecha_do_login")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaDoLogin;
    @Column(name = "fecha_do_logout")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaDoLogout;
    @Column(name = "user_session_name")
    private String userSessionName;
    @Column(name = "user_sesion_id", columnDefinition = "bigint")
    private BigInteger userSesionId;

    /**
     *
     */
    public AclLogin() {
    }

    /**
     * @param id
     */
    public AclLogin(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getIpUserSession() {
        return ipUserSession;
    }

    /**
     * @param ipUserSession
     */
    public void setIpUserSession(String ipUserSession) {
        this.ipUserSession = ipUserSession;
    }

    /**
     * @return
     */
    public Date getFechaDoLogin() {
        return fechaDoLogin;
    }

    /**
     * @param fechaDoLogin
     */
    public void setFechaDoLogin(Date fechaDoLogin) {
        this.fechaDoLogin = fechaDoLogin;
    }

    /**
     * @return
     */
    public Date getFechaDoLogout() {
        return fechaDoLogout;
    }

    /**
     * @param fechaDoLogout
     */
    public void setFechaDoLogout(Date fechaDoLogout) {
        this.fechaDoLogout = fechaDoLogout;
    }

    /**
     * @return
     */
    public String getUserSessionName() {
        return userSessionName;
    }

    /**
     * @param userSessionName
     */
    public void setUserSessionName(String userSessionName) {
        this.userSessionName = userSessionName;
    }

    /**
     * @return
     */
    public BigInteger getUserSesionId() {
        return userSesionId;
    }

    /**
     * @param userSesionId
     */
    public void setUserSesionId(BigInteger userSesionId) {
        this.userSesionId = userSesionId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AclLogin)) {
            return false;
        }
        AclLogin other = (AclLogin) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "AclLogin[ id=" + id + " ]";
    }

}
