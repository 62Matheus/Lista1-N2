import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Ex12PrincipalClinica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Ex12Clinica clinica = new Ex12Clinica();


        EX12Paciente p1 = new EX12Paciente("Ana");
        EX12Paciente p2 = new EX12Paciente("Bruno");
        EX12Paciente p3 = new EX12Paciente("Carla");
        EX12Paciente p4 = new EX12Paciente("Diego");


        LocalDateTime agora = LocalDateTime.now();
        clinica.agendarConsulta(new ConsultaMedica(p1, agora.plusHours(1), "Cardiologia"));
        clinica.agendarConsulta(new ConsultaMedica(p2, agora.plusHours(2), "Dermatologia"));
        clinica.agendarConsulta(new ConsultaMedica(p3, agora.plusDays(1).withHour(10), "Pediatria"));
        clinica.agendarConsulta(new ConsultaMedica(p4, agora.plusDays(2).withHour(11), "Ortopedia"));
        clinica.agendarConsulta(new ConsultaMedica(p1, agora.plusDays(2).withHour(14), "Neurologia"));

        clinica.agendarConsulta(new ConsultaMedica(p1, agora.plusDays(2).withHour(14), "Clínico Geral"));

        System.out.println("\n=== Consultas Agendadas ===");
        for (ConsultaMedica c : clinica.listarConsultas()) {
            System.out.println(c);
        }

        System.out.print("\nDigite o nome do paciente para buscar consultas: ");
        String nomeBusca = sc.nextLine();
        List<ConsultaMedica> porPaciente = clinica.buscarPorPaciente(nomeBusca);

        if (porPaciente.isEmpty()) {
            System.out.println("Nenhuma consulta encontrada para " + nomeBusca);

        } else {
            for (ConsultaMedica c : porPaciente) {
                System.out.println(c);
            }
        }

        System.out.print("\nDigite o nome do paciente da consulta a cancelar: ");
        String nomeCancela = sc.nextLine();
        System.out.print("Digite a data e hora exata da consulta (ano, mês, dia, hora, minuto separados por espaço): ");
        int ano = sc.nextInt();
        int mes = sc.nextInt();
        int dia = sc.nextInt();
        int hora = sc.nextInt();
        int minuto = sc.nextInt();
        LocalDateTime dataHoraCancela = LocalDateTime.of(ano, mes, dia, hora, minuto);

        boolean cancelou = clinica.cancelarConsulta(nomeCancela, dataHoraCancela);
        System.out.println(cancelou ? "Consulta cancelada com sucesso!" : "Consulta não encontrada!");

        System.out.println("\n=== Consultas Restantes ===");
        for (ConsultaMedica c : clinica.listarConsultas()) {
            System.out.println(c);
        }

        sc.close();
    }
}