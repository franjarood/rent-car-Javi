package repository;

import model.Model;

import java.util.ArrayList;

public class ModelRepository implements IModelRepository{

    private ArrayList<Model> models;
    private static ModelRepository modelRepository;


    @Override
    public Model findByDni(String dni) {
        return null;
    }

    @Override
    public void add(Model model) {

    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public ArrayList findAll() {
        return null;
    }

    @Override
    public Model findById(Long id) {
        return null;
    }

    @Override
    public void update(Model model) {

    }
}
