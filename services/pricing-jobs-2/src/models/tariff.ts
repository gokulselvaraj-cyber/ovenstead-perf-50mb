export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Tariff {
  id: string;
  region: string;
  note: string;
  score?: number;
  ratePercent: number;
  externalId: string;
  expiryDate?: string;
  amount: number;
  productCode: string;
  limitAmount?: number;
  term: number;
  priority: number;
  reasonCode?: string;
  branchCode: string;
  attempts: number;
  currency?: string;
  updatedAt: string;
  customerId: string;
  status?: string;
  createdAt: string;
  dueDate: string;
  channel?: string;
  accountId: string;
  feeAmount: number;
  reference?: string;
  approvedBy: string;
  effectiveDate: string;
  active?: boolean;
  riskBand: string;
}
