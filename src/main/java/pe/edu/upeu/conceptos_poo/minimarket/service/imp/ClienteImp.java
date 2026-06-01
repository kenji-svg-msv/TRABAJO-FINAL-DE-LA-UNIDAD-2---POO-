package pe.edu.upeu.conceptos_poo.minimarket.service.imp;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import pe.edu.upeu.conceptos_poo.minimarket.dto.ModeloDataAutocomplet;
import pe.edu.upeu.conceptos_poo.minimarket.modelos.Cliente;
import pe.edu.upeu.conceptos_poo.minimarket.repository.IClienteRepository;
import pe.edu.upeu.conceptos_poo.minimarket.repository.ICrudGenericoRepository;
import pe.edu.upeu.conceptos_poo.minimarket.service.ClienteService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteImp extends CRUD_GenericoServiceImp<Cliente,String> implements ClienteService {
    private final IClienteRepository clienteRepository;

    Logger logger= LoggerFactory.getLogger(ClienteService.class);

    @Override
    protected ICrudGenericoRepository<Cliente,String> getRepository() {
        return clienteRepository;
    }

    @Override
    public List<ModeloDataAutocomplet> listAutoCompletCliente() {
        List<ModeloDataAutocomplet> listarclientes = new ArrayList<>();
        try {
            for (Cliente cliente : clienteRepository.findAll()) {
                ModeloDataAutocomplet data = new ModeloDataAutocomplet();
                data.setIdx(cliente.getDniruc());
                data.setNameDysplay(cliente.getNombres());
                data.setOtherData(cliente.getTipoDocumento().name());
                listarclientes.add(data);
            }
        } catch (Exception e) {
            logger.error("Error durante la operación", e);
        }
        return listarclientes;
    }
}
