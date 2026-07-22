#!/bin/sh
# ======================================================================
#  🛹 AUTO-SAVE SESSION — Center-Park-SGE (Migracao Java)
# ======================================================================
#  Uso: sh monitoring/scripts/auto-save-session.sh "<mensagem>"
#
#  Salva o estado atual nos 3 niveis da estrategia hibrida:
#    1. InsightsRancarabosEAfins.txt (planejamentos / pendencias)
#    2. MONITORIA_DETALHADA.md (changelog de sessoes)
#    3. Whale remember (memoria persistente via agente)
# ======================================================================

MESSAGE="${1:-Auto-save em $(date '+%d/%m/%Y %H:%M')}"
DATE_TAG=$(date '+%d/%m/%Y %H:%M')
PROJECT_DIR="/home/ivan/Documentos/Projetos/java/center-park"

echo "============================================"
echo "  🛹 AUTO-SAVE SESSION — Center-Park-SGE"
echo "============================================"
echo ""
echo "📝 Mensagem: $MESSAGE"
echo "📂 Projeto:  $PROJECT_DIR"
echo ""
echo "📁 1/3 - InsightsRancarabosEAfins.txt"
echo "   📍 $PROJECT_DIR/InsightsRancarabosEAfins.txt"
echo "   ↪ Edite manualmente ou via Whale agent"
echo ""
echo "📁 2/3 - MONITORIA_DETALHADA.md"
echo "   📍 $PROJECT_DIR/monitoring/MONITORIA_DETALHADA.md"
echo "   ↪ Edite manualmente ou via Whale agent"
echo ""
echo "🐳 3/3 - Whale remember"
echo "   ↪ Use no Whale:"
echo "     remember scope=project type=reference \\"
echo '       name="auto-save-YYYYMMDD" \'
echo '       description="Auto-save $(date +%d/%m/%Y)" \'
echo '       content="$(cat "$PROJECT_DIR/InsightsRancarabosEAfins.txt" | head -50)"'
echo ""
echo "✅ Dica: Ambos os arquivos estao no .gitignore"
echo "   Nada vai para o git sem voce querer!"
echo ""
echo "============================================"
echo "  ShowRRasco! 🛹🔥"
echo "============================================"
