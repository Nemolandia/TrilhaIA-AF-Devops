const CHAVE = 'facens-demo';
const $ = (s) => document.querySelector(s);
const esc = (v) => String(v ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
const data = (v) => v ? new Date(v).toLocaleString('pt-BR') : '-';
function aviso(msg) { const el=$('#aviso'); el.textContent=msg; el.style.display='block'; setTimeout(()=>el.style.display='none',4500); }
async function api(path, method='GET', body) {
 const r=await fetch('/api'+path,{method,headers:{'Content-Type':'application/json','X-API-Key':CHAVE},body:body?JSON.stringify(body):undefined});
 const t=await r.text(); let j=null; try{j=t?JSON.parse(t):null;}catch{}
 if(!r.ok) throw new Error(j?.detail || `Erro ${r.status}`); return j;
}
function tabela(el, heads, rows) { el.innerHTML='<tr>'+heads.map(x=>`<th>${x}</th>`).join('')+'</tr>'+rows.map(row=>'<tr>'+row.map(x=>`<td>${esc(x)}</td>`).join('')+'</tr>').join(''); }
const campos=f=>Object.fromEntries(new FormData(f));
async function carregarColaboradores(){ const l=await api('/colaboradores'); tabela($('#t-colaboradores'),['Nome','E-mail','Cargo','Interesses'],l.map(c=>[c.nome,c.email,c.cargo,(c.interesses||[]).join(', ')])); }
async function carregarCursos(){ const l=await api('/cursos'); tabela($('#t-cursos'),['Título','Nível','Horas','Descrição'],l.map(c=>[c.titulo,c.nivel,c.cargaHoraria,c.descricao])); }
async function carregarTreinamentos(){ const l=await api('/treinamentos'); tabela($('#t-treinamentos'),['ID','Status','Amostras','Acurácia','Mensagem','Atualizado'],l.map(t=>[t.id?.slice(0,8),t.status,t.amostras,t.acuracia??'-',t.mensagem,data(t.atualizadoEm)])); }
function enviar(sel, fn){ $(sel).addEventListener('submit',async e=>{e.preventDefault();const b=e.target.querySelector('button');b.disabled=true;try{await fn(e.target);}catch(err){aviso(err.message);}finally{b.disabled=false;}}); }
enviar('#f-colaborador',async f=>{const d=campos(f);d.interesses=(d.interesses||'').split(',').map(x=>x.trim()).filter(Boolean);await api('/colaboradores','POST',d);f.reset();await carregarColaboradores();aviso('Colaborador cadastrado.');});
enviar('#f-curso',async f=>{const d=campos(f);d.cargaHoraria=Number(d.cargaHoraria);await api('/cursos','POST',d);f.reset();await carregarCursos();aviso('Curso cadastrado.');});
enviar('#f-treinamento',async f=>{await api('/treinamentos','POST',{amostras:Number(f.amostras.value)});await carregarTreinamentos();aviso('Solicitação registrada.');});
document.querySelectorAll('nav button').forEach(b=>b.addEventListener('click',()=>{document.querySelectorAll('nav button,section').forEach(x=>x.classList.remove('ativa'));b.classList.add('ativa');$('#'+b.dataset.aba).classList.add('ativa');}));
async function iniciar(){try{await Promise.all([carregarColaboradores(),carregarCursos(),carregarTreinamentos()]);}catch(e){aviso('Aguardando os serviços iniciarem...');setTimeout(iniciar,4000);}}
iniciar();setInterval(()=>{if($('#treinamentos').classList.contains('ativa'))carregarTreinamentos().catch(()=>{});},3000);
