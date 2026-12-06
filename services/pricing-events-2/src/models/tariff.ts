export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Tariff {
  id: string;
  approvedBy: string;
  active: boolean;
  attempts?: number;
  feeAmount: number;
  createdAt: string;
  dueDate?: string;
  region: string;
  updatedAt: string;
  customerId?: string;
  amount: number;
  priority: number;
  accountId?: string;
  term: number;
  riskBand: string;
  reference?: string;
  productCode: string;
  effectiveDate: string;
  reasonCode?: string;
  ratePercent: number;
  branchCode: string;
  channel?: string;
  externalId: string;
  score: number;
  currency?: string;
  limitAmount: number;
  expiryDate: string;
  note?: string;
  status: string;
}
