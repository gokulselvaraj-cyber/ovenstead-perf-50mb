export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Counterparty {
  id: string;
  attempts: number;
  feeAmount: number;
  currency?: string;
  region: string;
  externalId: string;
  updatedAt?: string;
  priority: number;
  note: string;
  status?: string;
  effectiveDate: string;
  ratePercent: number;
  riskBand?: string;
  term: number;
  channel: string;
  reference?: string;
  productCode: string;
  limitAmount: number;
  approvedBy?: string;
  accountId: string;
  active: boolean;
  dueDate?: string;
  expiryDate: string;
  amount: number;
  branchCode?: string;
  score: number;
  customerId: string;
  reasonCode?: string;
  createdAt: string;
}
