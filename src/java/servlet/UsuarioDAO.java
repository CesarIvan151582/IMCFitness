/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import jakarta.persistence.EntityManager;

/**
 *
 * @author m2_iv
 */
public class UsuarioDAO {
    private EntityManager em = JPAUtil.getEntityManager();

    public void save(Usuario u) {
        em.getTransaction().begin();
        em.persist(u);
        em.getTransaction().commit();
    }

    public Usuario findByUsername(String username) {
        return em.createQuery("SELECT u FROM Usuario u WHERE u.nombre_usuario = :username", Usuario.class)
                 .setParameter("username", username)
                 .getSingleResult();
    }   
}
