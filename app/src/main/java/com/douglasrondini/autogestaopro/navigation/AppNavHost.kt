package com.douglasrondini.autogestaopro.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.douglasrondini.autogestaopro.view.CadastroAlunoProvaScreen
import com.douglasrondini.autogestaopro.view.CadastroInstrutorScreen
import com.douglasrondini.autogestaopro.view.ConfirmacaoAulaAvulsaScreen
import com.douglasrondini.autogestaopro.view.ConsultaAlunosScreen
import com.douglasrondini.autogestaopro.view.DetalhesAlunoScreen
import com.douglasrondini.autogestaopro.view.HomeCfcScreen
import com.douglasrondini.autogestaopro.view.HomeInstrutorScreen
import com.douglasrondini.autogestaopro.view.ListaAlunosProvasScreen
import com.douglasrondini.autogestaopro.view.ListaAulasAvulsasScreen
import com.douglasrondini.autogestaopro.view.LoginScreen
import com.douglasrondini.autogestaopro.view.RegistroAulaAvulsaScreen
import com.douglasrondini.autogestaopro.view.ResultadoProvaScreen
import com.douglasrondini.autogestaopro.view.SelecionarListaScreen
import com.douglasrondini.autogestaopro.view.SplashScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("login") { LoginScreen(navController) }
        composable("homeInstrutor") { HomeInstrutorScreen(navController) }
        composable("selecionarLista") { SelecionarListaScreen(navController) }
        composable("listaAulas") { ListaAulasAvulsasScreen(navController) }
        composable("listaProva") { ListaAlunosProvasScreen(navController) }
        composable("registroAulaAvulsa") { RegistroAulaAvulsaScreen(navController) }
        composable("agendarProva") { CadastroAlunoProvaScreen(navController) }
        composable("resultadoProva") { ResultadoProvaScreen(navController) }
        composable("confirmaçãoAula") { ConfirmacaoAulaAvulsaScreen(navController) }

        composable("homeCfc") { HomeCfcScreen(navController) }
        composable("registroInstrutor") { CadastroInstrutorScreen(navController) }
        composable("consultaAlunosCfc") { ConsultaAlunosScreen(navController) }
        composable("detalhesAluno/{nome}/{cpf}/{matricula}") { backStackEntry ->
            val nome = backStackEntry.arguments?.getString("nome") ?: ""
            val cpf = backStackEntry.arguments?.getString("cpf") ?: ""
            val matricula = backStackEntry.arguments?.getString("matricula") ?: ""

            DetalhesAlunoScreen (
                navController = navController,
                alunoNome = nome,
                cpf = cpf,
                matricula = matricula
            )
        }
    }
}
